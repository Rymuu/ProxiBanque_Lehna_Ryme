package fr.proxibanque.entity;

public enum TypeClient {
    PARTICULIER(5_000),
    ENTREPRISE(50_000);

    // Découvert maximum toléré lors d'un audit
    private final double seuilDebiteurMax;

    TypeClient(double seuilDebiteurMax) {
        this.seuilDebiteurMax = seuilDebiteurMax;
    }

    public double getSeuilDebiteurMax() {
        return seuilDebiteurMax;
    }
}
