package sn.isep.exercices;

public class FraisTransfert {

    static final long FRAIS_MINIMUM = 100;
    static final long FRAIS_MAXIMUM = 5_000;

    public long frais(long montant) {
        if (montant <= 0) {
            throw new IllegalArgumentException("Montant invalide : " + montant);
        }
        long unPourCent = montant / 100;
        return Math.min(FRAIS_MAXIMUM, Math.max(FRAIS_MINIMUM, unPourCent));
    }
}
