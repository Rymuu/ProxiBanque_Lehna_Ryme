package fr.proxibanque.controller;

import fr.proxibanque.dto.AuditDto;
import fr.proxibanque.service.AuditService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AuditController {

    private final AuditService auditService;

    @GetMapping("agences/{numero}/audit")
    public AuditDto auditer(@PathVariable String numero) {
        return auditService.auditer(numero);
    }
}
