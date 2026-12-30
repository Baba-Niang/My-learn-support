package sn.isep.billetterie;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CarteBusTest {

    private CarteBus carte;

    @BeforeEach
    void preparer() {
        carte = new CarteBus();
    }

    @Test
    void une_carte_neuve_est_vide() {
        assertThat(carte.getSolde()).isEqualTo(0);
    }

    @Test
    void recharger_augmente_le_solde() {
        carte.recharger(5_000);
        assertThat(carte.getSolde()).isEqualTo(5_000);
    }

    @Test
    void deux_recharges_s_additionnent() {
        carte.recharger(5_000);
        carte.recharger(2_000);
        assertThat(carte.getSolde()).isEqualTo(7_000);
    }

    @ParameterizedTest
    @ValueSource(longs = {0, -1, -5_000})
    void une_recharge_nulle_ou_negative_est_refusee(long montant) {
        assertThatThrownBy(() -> carte.recharger(montant))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Montant invalide : " + montant);
    }

    @Test
    void payer_diminue_le_solde() {
        carte.recharger(5_000);
        carte.payer(1_500);
        assertThat(carte.getSolde()).isEqualTo(3_500);
    }

    @Test
    void payer_plus_que_le_solde_est_refuse() {
        carte.recharger(5_000);
        assertThatThrownBy(() -> carte.payer(5_001))
            .isInstanceOf(IllegalStateException.class)
            .hasMessage("Solde insuffisant");
        assertThat(carte.getSolde()).isEqualTo(5_000);
    }

    @Test
    void payer_tout_le_solde_est_accepte() {
        carte.recharger(5_000);
        carte.payer(5_000);
        assertThat(carte.getSolde()).isZero();
    }

    @ParameterizedTest
    @ValueSource(longs = {0, -1})
    void un_paiement_nul_ou_negatif_est_refuse(long montant) {
        assertThatThrownBy(() -> carte.payer(montant))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void le_plafond_exact_est_accepte() {
        carte.recharger(200_000);
        assertThat(carte.getSolde()).isEqualTo(200_000);
    }

    @Test
    void depasser_le_plafond_est_refuse() {
        carte.recharger(150_000);
        assertThatThrownBy(() -> carte.recharger(50_001))
            .isInstanceOf(IllegalStateException.class)
            .hasMessage("Plafond dépassé");
        assertThat(carte.getSolde()).isEqualTo(150_000);
    }
}
