package fr.proxibanque.dto;

import fr.proxibanque.entity.TypeClient;

public record AnomalieDto(
        String numeroCompte,
        Long clientId,
        String client,
        Long conseillerId,
        TypeClient typeClient,
        double solde,
        double seuilAutorise
) {
}
