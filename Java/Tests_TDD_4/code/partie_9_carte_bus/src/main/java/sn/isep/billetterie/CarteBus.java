package sn.isep.billetterie;

public class CarteBus {

    static final long PLAFOND = 200_000;

    private long solde = 0;

    public long getSolde() {
        return solde;
    }

    public void recharger(long montant) {
        verifierMontant(montant);
        if (solde + montant > PLAFOND) {
            throw new IllegalStateException("Plafond dépassé");
        }
        solde += montant;
    }

    public void payer(long montant) {
        verifierMontant(montant);
        if (montant > solde) {
            throw new IllegalStateException("Solde insuffisant");
        }
        solde -= montant;
    }

    private void verifierMontant(long montant) {
        if (montant <= 0) {
            throw new IllegalArgumentException("Montant invalide : " + montant);
        }
    }
}
