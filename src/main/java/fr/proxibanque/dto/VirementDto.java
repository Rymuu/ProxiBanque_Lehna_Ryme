package fr.proxibanque.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record VirementDto(
        @NotBlank(message = "Le compte source est obligatoire")
        String compteSource,
        @NotBlank(message = "Le compte destination est obligatoire")
        String compteDestination,
        @Positive(message = "Le montant doit être positif")
        double montant
) {
}
