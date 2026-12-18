# ProxiBanqueSI

Système d'information de la banque ProxiBanque : gestion des clients et de leurs comptes par
les conseillers, virements compte à compte, simulations de crédit et audit des agences.

**Stack** : Java 21, Spring Boot 4, Spring Data JPA, H2 (en mémoire), Bean Validation, Lombok, MapStruct.

## Lancer le projet

```bash
./mvnw spring-boot:run
```

L'API démarre sur `http://localhost:8080`. Des données de démo sont chargées au démarrage
(`DataInitializer`) : 1 agence `AG001`, 1 gérant, 1 conseiller, 3 clients, dont 2 volontairement
en anomalie pour démontrer l'audit.

Console H2 : `http://localhost:8080/h2-console` (JDBC URL : `jdbc:h2:mem:proxibanque`, utilisateur `sa`, sans mot de passe).

Le fichier `requests.http` contient un scénario de test complet (exécutable dans IntelliJ).

## Modélisation UML

Les diagrammes sont dans `docs/` (PlantUML) :

| Fichier | Contenu |
|---|---|
| `cas-utilisation.puml` | Acteurs (Conseiller, Gérant) et cas d'utilisation |
| `diagramme-classes.puml` | Modèle métier avec multiplicités, composition et agrégation |
| `diagramme-services.puml` | Services et leurs dépendances |

### Choix de modélisation

- **Le client n'est pas un acteur** : il n'utilise pas le SI, c'est le conseiller qui agit pour lui.
- **Le gérant réalise l'audit** : le sujet ne précise pas l'acteur, le gérant est responsable de son agence.
- **Client ◆ Compte (composition)** : supprimer un client supprime ses comptes.
- **Client ◇ CarteBancaire (agrégation)** : supprimer un client désactive ses cartes sans les supprimer.
- **`Personne` et `Compte` sont abstraits** : on ne crée jamais une personne ou un compte « générique ».
- **`TypeClient` (PARTICULIER / ENTREPRISE)** ajouté : nécessaire pour appliquer les seuils d'audit.

## Architecture

Architecture en couches, comme dans le projet coffee machine du cours :

```
controller  → endpoints REST + gestion centralisée des erreurs
dto         → objets d'échange de l'API (records validés)
mapper      → conversion entité ↔ DTO (MapStruct)
service     → logique applicative (interfaces + implémentations)
repository  → accès aux données (Spring Data JPA)
entity      → modèle métier JPA
config      → données de démo
```

## Fonctionnalités

| Méthode | Endpoint | Description |
|---|---|---|
| GET | `/clients` | Lister les clients |
| GET | `/clients/{id}` | Lire un client |
| POST | `/clients` | Créer un client (max 10 clients par conseiller) |
| PATCH | `/clients/{id}` | Modifier partiellement un client |
| DELETE | `/clients/{id}` | Supprimer un client (comptes supprimés, cartes désactivées) |
| GET | `/clients/{id}/comptes` | Consulter les comptes d'un client |
| POST | `/clients/{id}/comptes` | Ouvrir un compte courant ou épargne |
| POST | `/virements` | Virement compte à compte |
| POST | `/simulations/credit` | Simulation de crédit consommation ou immobilier |
| GET | `/agences/{numero}/audit` | Audit des comptes débiteurs d'une agence |

### Règles métier implémentées

- **Agence** : numéro d'identification de 5 caractères alphanumériques (`@Pattern` vérifié avant insertion).
- **Comptes** : au plus un compte courant et un compte épargne par client, numéro de compte unique.
- **Virement transactionnel** (`@Transactional`) : le débit et le crédit réussissent ensemble ou échouent ensemble.
- **Découvert** : compte courant autorisé jusqu'à -1 000 €, compte épargne sans découvert.
  Règle portée par l'entité (`montantDisponible()` polymorphe), pas par le service.
- **Simulation de crédit** : mensualité constante `M = C × t / (1 − (1 + t)^−n)`
  avec `t` = taux annuel / 12 et `n` = durée en mois. Taux et durées maximales par type
  de crédit définis dans l'enum `TypeCredit` (valeurs d'exemple : 5 % / 84 mois en
  consommation, 3,5 % / 300 mois en immobilier).
- **Audit** : signale les comptes de particuliers débiteurs de plus de 5 000 € et
  d'entreprises de plus de 50 000 €. Chaque anomalie indique le **conseiller responsable**
  pour qu'il puisse agir directement.
- **Codes HTTP** : 400 validation, 404 ressource introuvable, 422 règle métier violée.

## Périmètre et pistes d'évolution

- Gestion de patrimoine (clients fortunés) : hors périmètre, à la demande de l'enseignant.
- Tests automatisés (`@WebMvcTest`, `@DataJpaTest`) à ajouter.
- Migration vers une architecture hexagonale (ports / adapters), comme dans coffee-hexa.
