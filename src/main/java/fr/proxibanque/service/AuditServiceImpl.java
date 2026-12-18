package fr.proxibanque.service;

import fr.proxibanque.dto.AnomalieDto;
import fr.proxibanque.dto.AuditDto;
import fr.proxibanque.entity.*;
import fr.proxibanque.exception.RessourceIntrouvableException;
import fr.proxibanque.repository.AgenceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class AuditServiceImpl implements AuditService {

    private final AgenceRepository agenceRepository;

    @Override
    @Transactional(readOnly = true)
    public AuditDto auditer(String numeroAgence) {
        Agence agence = agenceRepository.findByNumero(numeroAgence)
                .orElseThrow(() -> new RessourceIntrouvableException("Agence introuvable : " + numeroAgence));

        List<AnomalieDto> anomalies = new ArrayList<>();
        int comptesAudites = 0;

        // Agence -> Gérant -> Conseillers -> Clients -> Comptes
        for (Conseiller conseiller : agence.getGerant().getConseillers()) {
            for (Client client : conseiller.getClients()) {
                List<Compte> comptes = Stream.of(client.getCompteCourant(), client.getCompteEpargne())
                        .filter(Objects::nonNull)
                        .map(c -> (Compte) c)
                        .toList();

                for (Compte compte : comptes) {
                    comptesAudites++;
                    double seuil = client.getType().getSeuilDebiteurMax();
                    if (compte.getSolde() < -seuil) {
                        anomalies.add(new AnomalieDto(
                                compte.getNumero(),
                                client.getId(),
                                client.getPrenom() + " " + client.getNom(),
                                conseiller.getId(),
                                client.getType(),
                                compte.getSolde(),
                                -seuil));
                    }
                }
            }
        }
        return new AuditDto(numeroAgence, comptesAudites, anomalies.size(), anomalies);
    }
}
