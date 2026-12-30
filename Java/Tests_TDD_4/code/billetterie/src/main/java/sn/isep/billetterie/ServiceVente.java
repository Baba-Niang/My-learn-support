package sn.isep.billetterie;

import java.time.Clock;
import java.time.LocalDateTime;

public class ServiceVente {

    private final CalculTarif tarif;
    private final Paiement paiement;
    private final Sms sms;
    private final Clock horloge;

    public ServiceVente(CalculTarif tarif, Paiement paiement, Sms sms, Clock horloge) {
        this.tarif = tarif;
        this.paiement = paiement;
        this.sms = sms;
        this.horloge = horloge;
    }

    public Ticket vendre(String telephone, int zone, int age, boolean etudiant) {
        if (telephone == null || telephone.isBlank()) {
            throw new IllegalArgumentException("Telephone obligatoire");
        }
        int prix = tarif.prix(zone, age, etudiant);
        if (prix > 0) {
            encaisser(telephone, prix);
        }
        Ticket ticket = new Ticket(telephone, zone, prix, LocalDateTime.now(horloge));
        confirmer(ticket);
        return ticket;
    }

    private void encaisser(String telephone, int prix) {
        boolean accepte;
        try {
            accepte = paiement.debiter(telephone, prix);
        } catch (RuntimeException panne) {
            throw new PaiementRefuseException("Paiement indisponible", panne);
        }
        if (!accepte) {
            throw new PaiementRefuseException("Paiement refuse");
        }
    }

    private void confirmer(Ticket ticket) {
        String message = "Ticket zone " + ticket.zone() + " : " + ticket.prix() + " FCFA";
        try {
            sms.envoyer(ticket.telephone(), message);
        } catch (RuntimeException panne) {
            System.err.println("SMS non envoye : " + panne.getMessage());
        }
    }
}
