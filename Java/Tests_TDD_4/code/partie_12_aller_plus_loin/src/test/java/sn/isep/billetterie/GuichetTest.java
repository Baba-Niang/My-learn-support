package sn.isep.billetterie;

import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;

class GuichetTest {

    private static final LocalDateTime MATIN = LocalDateTime.of(2026, 12, 1, 8, 30);

    @Test
    void le_ticket_imprime_est_complet() {
        Ticket ticket = new Guichet().imprimer("771234567", 2, 30, MATIN);

        assertAll("ticket imprimé",
            () -> assertThat(ticket.telephone()).isEqualTo("771234567"),
            () -> assertThat(ticket.zone()).isEqualTo(2),
            () -> assertThat(ticket.prix()).isEqualTo(400),
            () -> assertThat(ticket.achat()).isEqualTo(MATIN)
        );
    }
}
