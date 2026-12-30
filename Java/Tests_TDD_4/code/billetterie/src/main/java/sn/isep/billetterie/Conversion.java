package sn.isep.billetterie;

public class Conversion {

    static final double TAUX = 655.957;

    public double enEuros(int montantFcfa) {
        if (montantFcfa < 0) {
            throw new IllegalArgumentException("Montant negatif : " + montantFcfa);
        }
        return montantFcfa / TAUX;
    }
}
