package fr.proxibanque.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Client extends Personne {

    private String adresse;
    private String codePostal;
    private String ville;
    private String telephone;

    @Enumerated(EnumType.STRING)
    private TypeClient type;

    @ManyToOne
    private Conseiller conseiller;

    // Composition : supprimer le client supprime ses comptes
    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    private CompteCourant compteCourant;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    private CompteEpargne compteEpargne;

    // Agrégation : les cartes survivent au client (elles sont désactivées)
    @OneToMany(mappedBy = "client")
    private List<CarteBancaire> cartes = new ArrayList<>();
}
