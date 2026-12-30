package sn.isep.billetterie;

import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.params.provider.Arguments.arguments;

class RecetteTest {

    private static final LocalDateTime MATIN = LocalDateTime.of(2026, 12, 1, 8, 30);

    private static Ticket ticket(int prix) {
        return new Ticket("771234567", 1, prix, MATIN);
    }

    static List<Arguments> journees() {
        return List.of(
            arguments("aucune vente", List.of(), 0),
            arguments("une vente", List.of(ticket(400)), 400),
            arguments("trois ventes", List.of(ticket(200), ticket(400), ticket(600)), 1200),
            arguments("un ticket gratuit", List.of(ticket(400), ticket(0)), 400)
        );
    }

    @ParameterizedTest(name = "{0} : {2} FCFA")
    @MethodSource("journees")
    void la_recette_additionne_les_prix(String cas, List<Ticket> tickets, int attendu) {
        assertThat(new Recette().total(tickets)).isEqualTo(attendu);
    }
}
