package sn.isep.billetterie;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javax.sql.DataSource;

public class DepotTickets {

    private final DataSource source;

    public DepotTickets(DataSource source) {
        this.source = source;
    }

    public long enregistrer(Ticket ticket) {
        String sql = "insert into tickets (telephone, zone, prix, achat) values (?, ?, ?, ?)";
        try (Connection cx = source.getConnection();
             PreparedStatement ps = cx.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, ticket.telephone());
            ps.setInt(2, ticket.zone());
            ps.setInt(3, ticket.prix());
            ps.setTimestamp(4, Timestamp.valueOf(ticket.achat()));
            ps.executeUpdate();
            try (ResultSet cles = ps.getGeneratedKeys()) {
                cles.next();
                return cles.getLong(1);
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Enregistrement impossible", e);
        }
    }

    public Optional<Ticket> chercher(long id) {
        String sql = "select telephone, zone, prix, achat from tickets where id = ?";
        try (Connection cx = source.getConnection();
             PreparedStatement ps = cx.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(lire(rs)) : Optional.empty();
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Lecture impossible", e);
        }
    }

    public List<Ticket> chercherParTelephone(String telephone) {
        String sql = "select telephone, zone, prix, achat from tickets where telephone = ?";
        try (Connection cx = source.getConnection();
             PreparedStatement ps = cx.prepareStatement(sql)) {
            ps.setString(1, telephone);
            try (ResultSet rs = ps.executeQuery()) {
                List<Ticket> tickets = new ArrayList<>();
                while (rs.next()) {
                    tickets.add(lire(rs));
                }
                return tickets;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Lecture impossible", e);
        }
    }

    public int recetteDeLaZone(int zone) {
        String sql = "select sum(prix) from tickets where zone = ?";
        try (Connection cx = source.getConnection();
             PreparedStatement ps = cx.prepareStatement(sql)) {
            ps.setInt(1, zone);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Lecture impossible", e);
        }
    }

    private Ticket lire(ResultSet rs) throws SQLException {
        return new Ticket(rs.getString("telephone"), rs.getInt("zone"),
                rs.getInt("prix"), rs.getTimestamp("achat").toLocalDateTime());
    }
}
