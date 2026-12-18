package fr.proxibanque.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@DiscriminatorValue("EPARGNE")
@Getter
@Setter
@NoArgsConstructor
public class CompteEpargne extends Compte {

    private double taux = 0.03;

    public CompteEpargne(String numero, double solde) {
        super(numero, solde);
    }

    @Override
    protected double montantDisponible() {
        return getSolde(); // pas de découvert sur un compte épargne
    }
}
