package fr.proxibanque.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record SimulationCreditDto(
        @NotNull(message = "Le type de crédit est obligatoire")
        TypeCredit type,
        @Positive(message = "Le montant doit être positif")
        double montant,
        @Positive(message = "La durée doit être positive")
        int dureeMois
) {
}
