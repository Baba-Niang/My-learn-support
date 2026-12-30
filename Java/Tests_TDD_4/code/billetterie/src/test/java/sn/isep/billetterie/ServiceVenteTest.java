package sn.isep.billetterie;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ServiceVenteTest {

    private static final String TEL = "771234567";

    @Mock
    Paiement paiement;
    @Mock
    Sms sms;

    private final Clock horloge =
            Clock.fixed(Instant.parse("2026-12-01T08:30:00Z"), ZoneOffset.UTC);
    private ServiceVente service;

    @BeforeEach
    void preparer() {
        service = new ServiceVente(new CalculTarif(), paiement, sms, horloge);
    }

    @Test
    void une_vente_payee_produit_un_ticket_date_et_un_sms() {
        when(paiement.debiter(TEL, 400)).thenReturn(true);

        Ticket ticket = service.vendre(TEL, 2, 30, false);

        assertThat(ticket).isEqualTo(
                new Ticket(TEL, 2, 400, LocalDateTime.of(2026, 12, 1, 8, 30)));
        verify(paiement).debiter(TEL, 400);
        verify(sms).envoyer(TEL, "Ticket zone 2 : 400 FCFA");
    }

    @Test
    void un_paiement_refuse_bloque_la_vente_sans_sms() {
        when(paiement.debiter(TEL, 200)).thenReturn(false);

        assertThatThrownBy(() -> service.vendre(TEL, 1, 30, false))
            .isInstanceOf(PaiementRefuseException.class)
            .hasMessage("Paiement refuse");
        verify(sms, never()).envoyer(anyString(), anyString());
    }

    @Test
    void une_panne_du_paiement_bloque_la_vente_sans_sms() {
        when(paiement.debiter(TEL, 200)).thenThrow(new RuntimeException("reseau"));

        assertThatThrownBy(() -> service.vendre(TEL, 1, 30, false))
            .isInstanceOf(PaiementRefuseException.class)
            .hasMessage("Paiement indisponible");
        verify(sms, never()).envoyer(anyString(), anyString());
    }

    @Test
    void un_ticket_gratuit_ne_debite_rien() {
        Ticket ticket = service.vendre(TEL, 2, 3, false);

        assertThat(ticket.prix()).isZero();
        verifyNoInteractions(paiement);
        verify(sms).envoyer(TEL, "Ticket zone 2 : 0 FCFA");
    }

    @Test
    void une_panne_du_sms_ne_annule_pas_le_ticket() {
        when(paiement.debiter(TEL, 200)).thenReturn(true);
        doThrow(new RuntimeException("sms")).when(sms).envoyer(anyString(), anyString());

        Ticket ticket = service.vendre(TEL, 1, 30, false);

        assertThat(ticket.prix()).isEqualTo(200);
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"", "   "})
    void un_telephone_absent_est_refuse(String telephone) {
        assertThatThrownBy(() -> service.vendre(telephone, 1, 30, false))
            .isInstanceOf(IllegalArgumentException.class);
        verifyNoInteractions(paiement, sms);
    }
}
