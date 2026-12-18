package fr.proxibanque.dto;

// Tous les champs sont optionnels : on ne modifie que ceux qui sont envoyés (PATCH)
public record ClientUpdateDto(
        String nom,
        String prenom,
        String adresse,
        String codePostal,
        String ville,
        String telephone
) {
}
