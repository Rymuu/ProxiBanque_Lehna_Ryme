package fr.proxibanque.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Gerant extends Personne {

    @OneToOne(mappedBy = "gerant")
    private Agence agence;

    @OneToMany(mappedBy = "gerant")
    private List<Conseiller> conseillers = new ArrayList<>();

    public Gerant(String nom, String prenom) {
        super(nom, prenom);
    }
}
