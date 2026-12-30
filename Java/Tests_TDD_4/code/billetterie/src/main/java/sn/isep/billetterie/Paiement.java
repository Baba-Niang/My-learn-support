package sn.isep.billetterie;

public interface Paiement {
    boolean debiter(String telephone, int montantFcfa);
}
