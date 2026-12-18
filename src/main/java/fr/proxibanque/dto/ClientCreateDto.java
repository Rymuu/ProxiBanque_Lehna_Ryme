package fr.proxibanque.dto;

import fr.proxibanque.entity.TypeClient;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ClientCreateDto(
        @NotBlank(message = "Le nom est obligatoire")
        String nom,
        @NotBlank(message = "Le prénom est obligatoire")
        String prenom,
        String adresse,
        String codePostal,
        String ville,
        String telephone,
        @NotNull(message = "Le type de client est obligatoire")
        TypeClient type,
        @NotNull(message = "Le conseiller est obligatoire")
        Long conseillerId
) {
}
