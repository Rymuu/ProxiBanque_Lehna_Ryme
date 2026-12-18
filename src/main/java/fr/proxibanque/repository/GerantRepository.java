package fr.proxibanque.repository;

import fr.proxibanque.entity.Gerant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GerantRepository extends JpaRepository<Gerant, Long> {
}
