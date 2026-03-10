package edu.utvt.examen.data.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EstudianteRepository extends JpaRepository<edu.utvt.examen.data.enities.Estudiante, Long> {
}
