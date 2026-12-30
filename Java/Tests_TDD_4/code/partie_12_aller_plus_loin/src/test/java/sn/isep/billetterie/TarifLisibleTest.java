package sn.isep.billetterie;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Le tarif d'un ticket")
class TarifLisibleTest {

    private final CalculTarif calcul = new CalculTarif();

    @Test
    @DisplayName("60 ans et plus : moitié prix")
    void senior() {
        assertThat(calcul.prix(2, 60, false)).isEqualTo(200);
    }

    @Test
    @DisplayName("Moins de 5 ans : gratuit")
    void enfant() {
        assertThat(calcul.prix(2, 4, false)).isZero();
    }
}
