package sn.isep.billetterie;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CalculTarifTest {

    private final CalculTarif calcul = new CalculTarif();

    @ParameterizedTest(name = "zone {0}, {1} ans, etudiant={2} : {3} FCFA")
    @CsvSource({
        "3, 30, false, 600",
        "1,  5, false, 200",
        "1,  4, false,   0",
        "2, 59, false, 400",
        "2, 60, false, 200",
        "2, 20, true,  300",
        "2, 60, true,  200",
        "3,  0, false,   0"
    })
    void le_prix_suit_le_tableau_des_tarifs(int zone, int age, boolean etudiant, int attendu) {
        assertThat(calcul.prix(zone, age, etudiant)).isEqualTo(attendu);
    }

    @ParameterizedTest(name = "zone {0} refusee")
    @ValueSource(ints = {0, 4, -1})
    void une_zone_inconnue_est_refusee(int zone) {
        assertThatThrownBy(() -> calcul.prix(zone, 30, false))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Zone inconnue : " + zone);
    }

    @Test
    void un_age_negatif_est_refuse() {
        assertThatThrownBy(() -> calcul.prix(1, -1, false))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Age negatif : -1");
    }
}
