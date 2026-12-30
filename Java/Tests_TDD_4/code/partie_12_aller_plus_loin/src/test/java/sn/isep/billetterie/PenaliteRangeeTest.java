package sn.isep.billetterie;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("La pénalité de retard")
class PenaliteRangeeTest {

    private final CalculPenalite calcul = new CalculPenalite();

    @Nested
    @DisplayName("pour un adhérent ordinaire")
    class Ordinaire {

        @Test
        @DisplayName("3 jours : rien à payer")
        void troisJours() {
            assertThat(calcul.penalite(3, false)).isZero();
        }

        @Test
        @DisplayName("4 jours : 400 FCFA")
        void quatreJours() {
            assertThat(calcul.penalite(4, false)).isEqualTo(400);
        }
    }

    @Nested
    @DisplayName("pour un étudiant")
    class Etudiant {

        @Test
        @DisplayName("4 jours : 200 FCFA")
        void quatreJours() {
            assertThat(calcul.penalite(4, true)).isEqualTo(200);
        }
    }
}
