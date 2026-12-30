package sn.isep.billetterie;

import java.time.LocalDateTime;

public record Ticket(String telephone, int zone, int prix, LocalDateTime achat) {
}
