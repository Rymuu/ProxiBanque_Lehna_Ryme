package fr.proxibanque.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Conseiller extends Personne {

    public static final int MAX_CLIENTS = 10;

    @ManyToOne
    private Gerant gerant;

    @OneToMany(mappedBy = "conseiller")
    private List<Client> clients = new ArrayList<>();

    public Conseiller(String nom, String prenom, Gerant gerant) {
        super(nom, prenom);
        this.gerant = gerant;
    }

    public boolean peutAjouterClient() {
        return clients.size() < MAX_CLIENTS;
    }
}
