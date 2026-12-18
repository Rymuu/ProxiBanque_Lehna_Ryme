package fr.proxibanque.service;

import fr.proxibanque.dto.CompteDto;
import fr.proxibanque.dto.OuvertureCompteDto;
import fr.proxibanque.dto.TypeCompte;
import fr.proxibanque.entity.Client;
import fr.proxibanque.entity.Compte;
import fr.proxibanque.entity.CompteCourant;
import fr.proxibanque.entity.CompteEpargne;
import fr.proxibanque.exception.RessourceIntrouvableException;
import fr.proxibanque.repository.ClientRepository;
import fr.proxibanque.repository.CompteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class CompteServiceImpl implements CompteService {

    private final ClientRepository clientRepository;
    private final CompteRepository compteRepository;

    @Override
    @Transactional
    public CompteDto ouvrir(Long clientId, OuvertureCompteDto dto) {
        Client client = trouverClient(clientId);

        if (compteRepository.existsByNumero(dto.numero())) {
            throw new IllegalStateException("Numéro de compte déjà utilisé : " + dto.numero());
        }

        // Sujet : un client dispose d'AU PLUS un compte courant et un compte épargne
        Compte compte = switch (dto.type()) {
            case COURANT -> {
                if (client.getCompteCourant() != null) {
                    throw new IllegalStateException("Le client possède déjà un compte courant");
                }
                CompteCourant cc = new CompteCourant(dto.numero(), dto.soldeInitial());
                client.setCompteCourant(cc);
                yield cc;
            }
            case EPARGNE -> {
                if (client.getCompteEpargne() != null) {
                    throw new IllegalStateException("Le client possède déjà un compte épargne");
                }
                CompteEpargne ce = new CompteEpargne(dto.numero(), dto.soldeInitial());
                client.setCompteEpargne(ce);
                yield ce;
            }
        };
        // Pas de save() : le client est managed, la cascade ALL persiste le nouveau compte
        return toDto(compte);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CompteDto> lister(Long clientId) {
        Client client = trouverClient(clientId);
        return Stream.of(client.getCompteCourant(), client.getCompteEpargne())
                .filter(Objects::nonNull)
                .map(c -> toDto((Compte) c))
                .toList();
    }

    private Client trouverClient(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new RessourceIntrouvableException("Client introuvable : " + id));
    }

    private CompteDto toDto(Compte compte) {
        TypeCompte type = (compte instanceof CompteCourant) ? TypeCompte.COURANT : TypeCompte.EPARGNE;
        return new CompteDto(compte.getNumero(), type, compte.getSolde(), compte.getDateOuverture());
    }
}
