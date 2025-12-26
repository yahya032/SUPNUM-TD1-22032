package sys.monotoring.monotoring_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import sys.monotoring.monotoring_system.model.Serveur;

@Repository
public interface ServeurRepository extends JpaRepository<Serveur, Long> {

}