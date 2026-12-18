package fr.proxibanque.repository;

import fr.proxibanque.entity.Agence;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AgenceRepository extends JpaRepository<Agence, Long> {
    Optional<Agence> findByNumero(String numero);
}
