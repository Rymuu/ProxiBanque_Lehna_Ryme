package fr.proxibanque.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@DiscriminatorValue("COURANT")
@Getter
@Setter
@NoArgsConstructor
public class CompteCourant extends Compte {

    private double decouvertAutorise = 1000;

    public CompteCourant(String numero, double solde) {
        super(numero, solde);
    }

    @Override
    protected double montantDisponible() {
        return getSolde() + decouvertAutorise;
    }
}
