package sn.isep.billetterie;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class VenteEtDepotTest {

    @Test
    void un_ticket_vendu_se_range_et_se_relit() throws Exception {
        Clock horloge = Clock.fixed(Instant.parse("2026-12-01T08:30:00Z"), ZoneOffset.UTC);
        Paiement accepte = (telephone, montant) -> true;
        Sms muet = (telephone, message) -> { };
        ServiceVente service = new ServiceVente(new CalculTarif(), accepte, muet, horloge);

        try (BaseEnMemoire base = new BaseEnMemoire()) {
            DepotTickets depot = new DepotTickets(base.source());

            Ticket vendu = service.vendre("771234567", 2, 30, false);
            long id = depot.enregistrer(vendu);

            assertThat(depot.chercher(id)).contains(new Ticket(
                    "771234567", 2, 400, LocalDateTime.of(2026, 12, 1, 8, 30)));
            assertThat(depot.recetteDeLaZone(2)).isEqualTo(400);
        }
    }
}
