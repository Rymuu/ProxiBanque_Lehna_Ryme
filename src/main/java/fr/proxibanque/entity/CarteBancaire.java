package fr.proxibanque.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class CarteBancaire {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numero;

    @Enumerated(EnumType.STRING)
    private TypeCarte type;

    private boolean active = true;

    @ManyToOne
    private Client client;

    public CarteBancaire(String numero, TypeCarte type, Client client) {
        this.numero = numero;
        this.type = type;
        this.client = client;
    }

    public void desactiver() {
        this.active = false;
    }
}
