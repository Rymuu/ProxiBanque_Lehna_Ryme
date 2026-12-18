package fr.proxibanque.controller;

import fr.proxibanque.dto.VirementDto;
import fr.proxibanque.service.VirementService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("virements")
@RequiredArgsConstructor
public class VirementController {

    private final VirementService virementService;

    @PostMapping
    public ResponseEntity<Void> virement(@RequestBody @Valid VirementDto body) {
        virementService.virement(body.compteSource(), body.compteDestination(), body.montant());
        return ResponseEntity.noContent().build();
    }
}
