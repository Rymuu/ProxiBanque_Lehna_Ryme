package fr.proxibanque.controller;

import fr.proxibanque.dto.CompteDto;
import fr.proxibanque.dto.OuvertureCompteDto;
import fr.proxibanque.service.CompteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("clients/{clientId}/comptes")
@RequiredArgsConstructor
public class CompteController {

    private final CompteService compteService;

    @GetMapping
    public List<CompteDto> lister(@PathVariable Long clientId) {
        return compteService.lister(clientId);
    }

    @PostMapping
    public ResponseEntity<CompteDto> ouvrir(@PathVariable Long clientId,
                                            @RequestBody @Valid OuvertureCompteDto body) {
        return ResponseEntity.status(HttpStatus.CREATED).body(compteService.ouvrir(clientId, body));
    }
}
