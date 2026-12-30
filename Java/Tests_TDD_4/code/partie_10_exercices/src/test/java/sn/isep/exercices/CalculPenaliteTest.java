package sn.isep.exercices;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CalculPenaliteTest {

    private final CalculPenalite calcul = new CalculPenalite();

    @ParameterizedTest(name = "{0} jours, etudiant={1} : {2} FCFA")
    @CsvSource({
        "0,   false,    0",
        "3,   false,    0",
        "4,   false,  400",
        "50,  false, 5000",
        "51,  false, 5000",
        "3,   true,     0",
        "4,   true,   200",
        "51,  true,  2550",
        "101, true,  5000"
    })
    void la_penalite_suit_le_reglement(int jours, boolean etudiant, int attendue) {
        assertThat(calcul.penalite(jours, etudiant)).isEqualTo(attendue);
    }

    @Test
    void un_retard_negatif_est_refuse() {
        assertThatThrownBy(() -> calcul.penalite(-1, false))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Retard negatif : -1");
    }
}
