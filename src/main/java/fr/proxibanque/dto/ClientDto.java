package fr.proxibanque.dto;

import fr.proxibanque.entity.TypeClient;

public record ClientDto(
        Long id,
        String nom,
        String prenom,
        String adresse,
        String codePostal,
        String ville,
        String telephone,
        TypeClient type,
        Long conseillerId
) {
}
