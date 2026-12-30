package sn.isep.billetterie;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("Une carte de bus")
class CarteBusRangeeTest {

    private CarteBus carte;

    @BeforeEach
    void creerLaCarte() {
        carte = new CarteBus();
    }

    @Test
    @DisplayName("est vide au départ")
    void vide() {
        assertThat(carte.getSolde()).isZero();
    }

    @Nested
    @DisplayName("avec 5 000 FCFA")
    class Rechargee {

        @BeforeEach
        void recharger() {
            carte.recharger(5_000);
        }

        @Test
        @DisplayName("on peut payer 1 500")
        void payer() {
            carte.payer(1_500);
            assertThat(carte.getSolde()).isEqualTo(3_500);
        }

        @Test
        @DisplayName("payer 5 001 est refusé")
        void payerTrop() {
            assertThatThrownBy(() -> carte.payer(5_001))
                .isInstanceOf(IllegalStateException.class);
        }
    }

    @Nested
    @DisplayName("au plafond")
    class AuPlafond {

        @BeforeEach
        void remplir() {
            carte.recharger(200_000);
        }

        @Test
        @DisplayName("recharger 1 FCFA est refusé")
        void rechargerTrop() {
            assertThatThrownBy(() -> carte.recharger(1))
                .isInstanceOf(IllegalStateException.class);
        }
    }
}
