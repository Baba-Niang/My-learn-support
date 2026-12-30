package sn.isep.billetterie;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;

class TrajetTest {

    @Test
    void le_retour_inverse_les_villes_et_garde_la_duree() {
        Trajet retour = new Trajet("Dakar", "Diamniadio", 45).retour();

        assertAll("trajet retour",
            () -> assertThat(retour.depart()).isEqualTo("Diamniadio"),
            () -> assertThat(retour.arrivee()).isEqualTo("Dakar"),
            () -> assertThat(retour.minutes()).isEqualTo(45)
        );
    }
}
