package sn.isep.billetterie;

import java.time.LocalDateTime;

public class Guichet {

    private final CalculTarif tarif = new CalculTarif();

    public Ticket imprimer(String telephone, int zone, int age, LocalDateTime achat) {
        int prix = tarif.prix(zone, age, false);
        return new Ticket(telephone, zone, prix, achat);
    }
}
