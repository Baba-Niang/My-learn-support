package sn.isep.billetterie;

import java.util.List;

public class Recette {

    public int total(List<Ticket> tickets) {
        int total = 0;
        for (Ticket ticket : tickets) {
            total += ticket.prix();
        }
        return total;
    }
}
