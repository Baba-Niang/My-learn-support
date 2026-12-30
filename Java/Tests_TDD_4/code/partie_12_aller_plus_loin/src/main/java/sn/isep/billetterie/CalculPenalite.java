package sn.isep.billetterie;

public class CalculPenalite {

    public int penalite(int joursDeRetard, boolean etudiant) {
        if (joursDeRetard < 0) {
            throw new IllegalArgumentException("Retard negatif : " + joursDeRetard);
        }
        if (joursDeRetard <= 3) {
            return 0;
        }
        int montant = joursDeRetard * 100;
        if (etudiant) {
            montant = montant / 2;
        }
        return Math.min(montant, 5_000);
    }
}
