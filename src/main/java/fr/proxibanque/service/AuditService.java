package fr.proxibanque.service;

import fr.proxibanque.dto.AuditDto;

public interface AuditService {
    AuditDto auditer(String numeroAgence);
}
