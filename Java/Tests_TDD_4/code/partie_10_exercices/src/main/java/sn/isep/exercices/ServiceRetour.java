package sn.isep.exercices;

public class ServiceRetour {

    private final CalculPenalite calcul;
    private final Caisse caisse;
    private final Courriel courriel;

    public ServiceRetour(CalculPenalite calcul, Caisse caisse, Courriel courriel) {
        this.calcul = calcul;
        this.caisse = caisse;
        this.courriel = courriel;
    }

    public int rendre(String adherent, int joursDeRetard, boolean etudiant) {
        int penalite = calcul.penalite(joursDeRetard, etudiant);
        if (penalite > 0) {
            caisse.facturer(adherent, penalite);
            courriel.envoyer(adherent, "Penalite : " + penalite + " FCFA");
        }
        return penalite;
    }
}
