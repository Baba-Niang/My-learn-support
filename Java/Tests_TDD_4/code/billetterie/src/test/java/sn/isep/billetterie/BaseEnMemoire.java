package sn.isep.billetterie;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.sql.DataSource;
import org.h2.jdbcx.JdbcDataSource;

class BaseEnMemoire implements AutoCloseable {

    private final JdbcDataSource source = new JdbcDataSource();
    private final Connection gardienne;

    BaseEnMemoire() throws SQLException {
        source.setURL("jdbc:h2:mem:" + UUID.randomUUID());
        gardienne = source.getConnection();
        try (Statement st = gardienne.createStatement()) {
            st.execute("runscript from 'classpath:schema.sql'");
        }
    }

    DataSource source() {
        return source;
    }

    List<Map<String, Object>> lignes(String requete) throws SQLException {
        List<Map<String, Object>> lignes = new ArrayList<>();
        try (Statement st = gardienne.createStatement();
             ResultSet rs = st.executeQuery(requete)) {
            while (rs.next()) {
                Map<String, Object> ligne = new LinkedHashMap<>();
                for (int i = 1; i <= rs.getMetaData().getColumnCount(); i++) {
                    Object valeur = rs.getObject(i);
                    if (valeur instanceof java.sql.Timestamp t) {
                        valeur = t.toLocalDateTime();
                    }
                    ligne.put(rs.getMetaData().getColumnName(i).toLowerCase(), valeur);
                }
                lignes.add(ligne);
            }
        }
        return lignes;
    }

    @Override
    public void close() throws SQLException {
        gardienne.close();
    }
}
