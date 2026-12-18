package fr.proxibanque.dto;

import java.util.List;

public record AuditDto(
        String agence,
        int comptesAudites,
        int nombreAnomalies,
        List<AnomalieDto> anomalies
) {
}
