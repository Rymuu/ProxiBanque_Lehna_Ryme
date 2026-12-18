package fr.proxibanque.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record OuvertureCompteDto(
        @NotNull(message = "Le type de compte est obligatoire")
        TypeCompte type,
        @NotBlank(message = "Le numéro de compte est obligatoire")
        String numero,
        @PositiveOrZero(message = "Le solde initial ne peut pas être négatif")
        double soldeInitial
) {
}
