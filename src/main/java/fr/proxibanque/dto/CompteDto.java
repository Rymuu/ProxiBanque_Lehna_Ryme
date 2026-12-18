package fr.proxibanque.dto;

import java.time.LocalDate;

public record CompteDto(
        String numero,
        TypeCompte type,
        double solde,
        LocalDate dateOuverture
) {
}
