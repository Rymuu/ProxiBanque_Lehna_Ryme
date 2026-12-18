package fr.proxibanque.config;

import fr.proxibanque.entity.*;
import fr.proxibanque.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final GerantRepository gerantRepository;
    private final AgenceRepository agenceRepository;
    private final ConseillerRepository conseillerRepository;
    private final ClientRepository clientRepository;
    private final CarteBancaireRepository carteRepository;

    @Override
    public void run(String... args) {
        Gerant gerant = gerantRepository.save(new Gerant("Martin", "Sophie"));

        Agence agence = new Agence("AG001", LocalDate.of(2010, 1, 15));
        agence.setGerant(gerant);
        agenceRepository.save(agence);

        Conseiller conseiller = conseillerRepository.save(new Conseiller("Durand", "Paul", gerant));

        // Client sain : 2 comptes, 1 carte
        Client jean = client("Dupont", "Jean", TypeClient.PARTICULIER, conseiller);
        jean.setCompteCourant(new CompteCourant("CC001", 2_500));
        jean.setCompteEpargne(new CompteEpargne("CE001", 10_000));
        clientRepository.save(jean);
        carteRepository.save(new CarteBancaire("4970-0000-0000-0001", TypeCarte.VISA_PREMIER, jean));

        // Anomalie particulier : débiteur de plus de 5 000 €
        Client marie = client("Leroy", "Marie", TypeClient.PARTICULIER, conseiller);
        marie.setCompteCourant(new CompteCourant("CC002", -6_000));
        clientRepository.save(marie);

        // Anomalie entreprise : débiteur de plus de 50 000 €
        Client boulangerie = client("Boulangerie", "Du Coin", TypeClient.ENTREPRISE, conseiller);
        boulangerie.setCompteCourant(new CompteCourant("CC003", -60_000));
        clientRepository.save(boulangerie);
    }

    private Client client(String nom, String prenom, TypeClient type, Conseiller conseiller) {
        Client c = new Client();
        c.setNom(nom);
        c.setPrenom(prenom);
        c.setAdresse("1 rue de la Paix");
        c.setCodePostal("75001");
        c.setVille("Paris");
        c.setTelephone("0102030405");
        c.setType(type);
        c.setConseiller(conseiller);
        return c;
    }
}
