package sn.isep.exercices;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;

@ExtendWith(MockitoExtension.class)
class ServiceRetourTest {

    @Mock
    Caisse caisse;
    @Mock
    Courriel courriel;

    private ServiceRetour service;

    @BeforeEach
    void preparer() {
        service = new ServiceRetour(new CalculPenalite(), caisse, courriel);
    }

    @Test
    void un_retour_en_retard_est_facture_et_annonce() {
        int penalite = service.rendre("Awa", 4, false);

        assertThat(penalite).isEqualTo(400);
        verify(caisse).facturer("Awa", 400);
        verify(courriel).envoyer("Awa", "Penalite : 400 FCFA");
    }

    @Test
    void un_retour_a_temps_ne_facture_et_n_envoie_rien() {
        assertThat(service.rendre("Awa", 3, false)).isZero();
        verifyNoInteractions(caisse, courriel);
    }

    @Test
    void un_retard_impossible_ne_facture_et_n_envoie_rien() {
        assertThatThrownBy(() -> service.rendre("Awa", -1, false))
            .isInstanceOf(IllegalArgumentException.class);
        verifyNoInteractions(caisse, courriel);
    }
}
