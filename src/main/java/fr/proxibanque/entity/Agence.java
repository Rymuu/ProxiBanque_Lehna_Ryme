package fr.proxibanque.entity;

import jakarta.persistence.*;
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
