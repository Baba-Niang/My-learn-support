package sn.isep.billetterie;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.Map;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class DepotTicketsTest {

    private static final String TEL = "771234567";
    private static final String AUTRE = "780000001";
    private static final LocalDateTime MATIN = LocalDateTime.of(2026, 12, 1, 8, 30);

    private BaseEnMemoire base;
    private DepotTickets depot;

    @BeforeEach
    void preparer() throws SQLException {
        base = new BaseEnMemoire();
        depot = new DepotTickets(base.source());
    }

    @AfterEach
    void nettoyer() throws SQLException {
        base.close();
    }

    private long vendre(String telephone, int zone, int prix) {
        return depot.enregistrer(new Ticket(telephone, zone, prix, MATIN));
    }

    @Test
    void un_ticket_enregistre_se_relit_a_l_identique() {
        long id = vendre(TEL, 2, 400);
        assertThat(depot.chercher(id)).contains(new Ticket(TEL, 2, 400, MATIN));
    }

    @Test
    void chaque_valeur_est_ecrite_dans_sa_colonne() throws SQLException {
        vendre(TEL, 2, 400);
        Map<String, Object> ligne =
                base.lignes("select telephone, zone, prix, achat from tickets").get(0);
        assertThat(ligne.get("telephone")).isEqualTo(TEL);
        assertThat(ligne.get("zone")).isEqualTo(2);
        assertThat(ligne.get("prix")).isEqualTo(400);
        assertThat(ligne.get("achat")).isEqualTo(MATIN);
    }

    @Test
    void la_recette_additionne_uniquement_la_zone_demandee() {
        vendre(TEL, 2, 400);
        vendre(AUTRE, 2, 300);
        vendre(AUTRE, 1, 200);
        vendre(AUTRE, 3, 600);
        assertThat(depot.recetteDeLaZone(2)).isEqualTo(700);
    }

    @Test
    void un_ticket_sans_telephone_est_refuse() {
        assertThatThrownBy(() -> vendre(null, 2, 400))
            .isInstanceOf(IllegalStateException.class)
            .hasMessageContaining("Enregistrement impossible");
        assertThat(depot.recetteDeLaZone(2)).isZero();
    }

    @Test
    void un_identifiant_inconnu_ne_donne_rien() {
        assertThat(depot.chercher(999)).isEmpty();
    }

    @Test
    void une_zone_sans_vente_a_une_recette_nulle() {
        assertThat(depot.recetteDeLaZone(3)).isZero();
    }

    @Test
    void la_recherche_par_telephone_ignore_les_autres_clients() {
        vendre(TEL, 2, 400);
        vendre(AUTRE, 3, 600);
        vendre(TEL, 1, 200);
        assertThat(depot.chercherParTelephone(TEL))
            .extracting(Ticket::zone)
            .containsExactlyInAnyOrder(1, 2);
    }
}
