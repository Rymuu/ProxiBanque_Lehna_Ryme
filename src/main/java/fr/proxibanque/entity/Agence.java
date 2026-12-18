package fr.proxibanque.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Agence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Sujet : numéro d'identification de 5 caractères alphanumériques
    @Pattern(regexp = "[A-Za-z0-9]{5}", message = "Le numéro d'agence doit contenir 5 caractères alphanumériques")
    @Column(length = 5, unique = true, nullable = false)
    private String numero;

    private LocalDate dateCreation;

    @OneToOne
    @JoinColumn(name = "gerant_id")
    private Gerant gerant;

    public Agence(String numero, LocalDate dateCreation) {
        this.numero = numero;
        this.dateCreation = dateCreation;
    }
}
