package fr.proxibanque.controller;

import fr.proxibanque.dto.ClientCreateDto;
import fr.proxibanque.dto.ClientDto;
import fr.proxibanque.dto.ClientUpdateDto;
import fr.proxibanque.service.ClientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("clients")
@RequiredArgsConstructor
public class ClientController {

    private final ClientService clientService;

    @GetMapping
    public List<ClientDto> lister() {
        return clientService.lister();
    }

    @GetMapping("{id}")
    public ClientDto lire(@PathVariable Long id) {
        return clientService.lire(id);
    }

    @PostMapping
    public ResponseEntity<ClientDto> creer(@RequestBody @Valid ClientCreateDto body,
                                           UriComponentsBuilder uriBuilder) {
        ClientDto cree = clientService.creer(body);
        URI location = uriBuilder.path("clients/{id}").buildAndExpand(cree.id()).toUri();
        return ResponseEntity.created(location).body(cree);
    }

    @PatchMapping("{id}")
    public ClientDto modifier(@PathVariable Long id, @RequestBody @Valid ClientUpdateDto body) {
        return clientService.modifier(id, body);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        clientService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}
