package fr.proxibanque.service;

import fr.proxibanque.entity.Compte;
import fr.proxibanque.exception.RessourceIntrouvableException;
import fr.proxibanque.repository.CompteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class VirementServiceImpl implements VirementService {

    private final CompteRepository compteRepository;

    @Override
    @Transactional
    public void virement(String compteSource, String compteDestination, double montant) {
        if (compteSource.equals(compteDestination)) {
            throw new IllegalArgumentException("Les comptes source et destination doivent être différents");
        }
        Compte source = trouver(compteSource);
        Compte destination = trouver(compteDestination);

        source.debiter(montant);       // lève une exception si solde insuffisant
        destination.crediter(montant);
        // Pas de save() : les entités sont "managed", la transaction écrit les changements
    }

    private Compte trouver(String numero) {
        return compteRepository.findByNumero(numero)
                .orElseThrow(() -> new RessourceIntrouvableException("Compte introuvable : " + numero));
    }
}
