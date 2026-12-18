package fr.proxibanque.repository;

import fr.proxibanque.entity.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CompteRepository extends JpaRepository<Compte, Long> {
    Optional<Compte> findByNumero(String numero);
    boolean existsByNumero(String numero);
}
