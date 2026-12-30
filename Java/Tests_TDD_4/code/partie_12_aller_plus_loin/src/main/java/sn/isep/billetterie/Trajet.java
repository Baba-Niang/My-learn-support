package sn.isep.billetterie;

public record Trajet(String depart, String arrivee, int minutes) {

    public Trajet retour() {
        return new Trajet(arrivee, depart, minutes);
    }
}
