package fr.proxibanque.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "type_compte")
@Getter
@Setter
@NoArgsConstructor
public abstract class Compte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String numero;

    private double solde;
    private LocalDate dateOuverture = LocalDate.now();

    protected Compte(String numero, double solde) {
        this.numero = numero;
        this.solde = solde;
    }

    /** Montant maximum qu'on peut retirer (dépend du type de compte). */
    protected abstract double montantDisponible();

    public void debiter(double montant) {
        if (montant <= 0) {
            throw new IllegalArgumentException("Le montant doit être positif");
        }
        if (montant > montantDisponible()) {
            throw new IllegalStateException("Solde insuffisant sur le compte " + numero);
        }
        solde -= montant;
    }

    public void crediter(double montant) {
        if (montant <= 0) {
            throw new IllegalArgumentException("Le montant doit être positif");
        }
        solde += montant;
    }
}
