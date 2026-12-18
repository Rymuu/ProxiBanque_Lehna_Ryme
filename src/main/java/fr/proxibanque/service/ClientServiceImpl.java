package fr.proxibanque.service;

import fr.proxibanque.dto.ClientCreateDto;
import fr.proxibanque.dto.ClientDto;
import fr.proxibanque.dto.ClientUpdateDto;
import fr.proxibanque.entity.CarteBancaire;
import fr.proxibanque.entity.Client;
import fr.proxibanque.entity.Conseiller;
import fr.proxibanque.exception.RessourceIntrouvableException;
import fr.proxibanque.mapper.ClientMapper;
import fr.proxibanque.repository.ClientRepository;
import fr.proxibanque.repository.ConseillerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {

    private final ClientRepository clientRepository;
    private final ConseillerRepository conseillerRepository;
    private final ClientMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public List<ClientDto> lister() {
        return clientRepository.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ClientDto lire(Long id) {
        return mapper.toDto(trouver(id));
    }

    @Override
    @Transactional
    public ClientDto creer(ClientCreateDto dto) {
        Conseiller conseiller = conseillerRepository.findById(dto.conseillerId())
                .orElseThrow(() -> new RessourceIntrouvableException("Conseiller introuvable : " + dto.conseillerId()));

        // Règle du sujet : un conseiller gère au plus 10 clients
        if (!conseiller.peutAjouterClient()) {
            throw new IllegalStateException("Le conseiller gère déjà " + Conseiller.MAX_CLIENTS + " clients");
        }

        Client client = mapper.toEntity(dto);
        client.setConseiller(conseiller);
        conseiller.getClients().add(client);
        return mapper.toDto(clientRepository.save(client));
    }

    @Override
    @Transactional
    public ClientDto modifier(Long id, ClientUpdateDto dto) {
        Client client = trouver(id);
        mapper.updateEntity(client, dto);
        return mapper.toDto(client);
    }

    @Override
    @Transactional
    public void supprimer(Long id) {
        Client client = trouver(id);

        // Agrégation : les cartes ne sont pas supprimées, seulement désactivées et détachées
        for (CarteBancaire carte : client.getCartes()) {
            carte.desactiver();
            carte.setClient(null);
        }
        client.getCartes().clear();

        if (client.getConseiller() != null) {
            client.getConseiller().getClients().remove(client);
        }

        // Composition : cascade ALL supprime le compte courant et le compte épargne
        clientRepository.delete(client);
    }

    private Client trouver(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new RessourceIntrouvableException("Client introuvable : " + id));
    }
}
