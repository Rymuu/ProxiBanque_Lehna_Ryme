package fr.proxibanque.repository;

import fr.proxibanque.entity.CarteBancaire;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarteBancaireRepository extends JpaRepository<CarteBancaire, Long> {
}
