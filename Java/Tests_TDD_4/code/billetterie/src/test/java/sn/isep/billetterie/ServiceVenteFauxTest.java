package sn.isep.billetterie;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ServiceVenteFauxTest {

    static class PaiementQuiAccepte implements Paiement {
        int debits = 0;

        @Override
        public boolean debiter(String telephone, int montantFcfa) {
            debits++;
            return true;
        }
    }

    static class PaiementQuiRefuse implements Paiement {
        @Override
        public boolean debiter(String telephone, int montantFcfa) {
            return false;
        }
    }

    static class SmsEspion implements Sms {
        final List<String> messages = new ArrayList<>();

        @Override
        public void envoyer(String telephone, String message) {
            messages.add(telephone + " | " + message);
        }
    }

    private final Clock horloge =
            Clock.fixed(Instant.parse("2026-12-01T08:30:00Z"), ZoneOffset.UTC);
    private final SmsEspion sms = new SmsEspion();

    @Test
    void une_vente_debite_une_fois_et_envoie_un_sms() {
        PaiementQuiAccepte paiement = new PaiementQuiAccepte();
        ServiceVente service = new ServiceVente(new CalculTarif(), paiement, sms, horloge);

        service.vendre("771234567", 2, 30, false);

        assertThat(paiement.debits).isEqualTo(1);
        assertThat(sms.messages).containsExactly("771234567 | Ticket zone 2 : 400 FCFA");
    }

    @Test
    void un_paiement_refuse_bloque_la_vente() {
        ServiceVente service =
                new ServiceVente(new CalculTarif(), new PaiementQuiRefuse(), sms, horloge);

        assertThatThrownBy(() -> service.vendre("771234567", 2, 30, false))
            .isInstanceOf(PaiementRefuseException.class)
            .hasMessage("Paiement refuse");
        assertThat(sms.messages).isEmpty();
    }
}
