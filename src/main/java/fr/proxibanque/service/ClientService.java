package fr.proxibanque.service;

import fr.proxibanque.dto.ClientCreateDto;
import fr.proxibanque.dto.ClientDto;
import fr.proxibanque.dto.ClientUpdateDto;

import java.util.List;

public interface ClientService {
    List<ClientDto> lister();
    ClientDto lire(Long id);
    ClientDto creer(ClientCreateDto dto);
    ClientDto modifier(Long id, ClientUpdateDto dto);
    void supprimer(Long id);
}
