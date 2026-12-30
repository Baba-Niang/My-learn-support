package sn.isep.billetterie;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.within;

class ConversionTest {

    private final Conversion conversion = new Conversion();

    @ParameterizedTest(name = "{0} FCFA = {1} euros")
    @CsvSource({
        "0,         0.0",
        "1000,   1.5245",
        "655957, 1000.0"
    })
    void la_conversion_suit_le_taux_fixe(int fcfa, double euros) {
        assertThat(conversion.enEuros(fcfa)).isCloseTo(euros, within(0.0001));
    }

    @Test
    void un_montant_negatif_est_refuse() {
        assertThatThrownBy(() -> conversion.enEuros(-1))
            .isInstanceOf(IllegalArgumentException.class);
    }
}
