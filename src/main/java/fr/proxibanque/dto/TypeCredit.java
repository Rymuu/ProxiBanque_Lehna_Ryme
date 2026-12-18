package fr.proxibanque.dto;

public enum TypeCredit {
    // Taux annuels et durées max : valeurs d'exemple
    CONSOMMATION(0.05, 84),
    IMMOBILIER(0.035, 300);

    private final double tauxAnnuel;
    private final int dureeMaxMois;

    TypeCredit(double tauxAnnuel, int dureeMaxMois) {
        this.tauxAnnuel = tauxAnnuel;
        this.dureeMaxMois = dureeMaxMois;
    }

    public double getTauxAnnuel() {
        return tauxAnnuel;
    }

    public int getDureeMaxMois() {
        return dureeMaxMois;
    }
}
