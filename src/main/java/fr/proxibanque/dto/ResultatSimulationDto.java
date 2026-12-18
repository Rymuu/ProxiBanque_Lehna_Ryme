package fr.proxibanque.dto;

public record ResultatSimulationDto(
        TypeCredit type,
        double montant,
        int dureeMois,
        double tauxAnnuel,
        double mensualite,
        double coutTotal,
        double coutDuCredit
) {
}
