package sn.isep.exercices;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class FraisTransfertTest {

    private final FraisTransfert calcul = new FraisTransfert();

    @ParameterizedTest(name = "{0} FCFA -> frais {1}")
    @CsvSource({
        "1,       100",
        "5000,    100",
        "10000,   100",
        "20000,   200",
        "500000, 5000",
        "500100, 5000",
        "900000, 5000"
    })
    void les_frais_suivent_le_montant(long montant, long attendus) {
        assertThat(calcul.frais(montant)).isEqualTo(attendus);
    }

    @ParameterizedTest
    @ValueSource(longs = {0, -1})
    void un_montant_nul_ou_negatif_est_refuse(long montant) {
        assertThatThrownBy(() -> calcul.frais(montant))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Montant invalide : " + montant);
    }
}
