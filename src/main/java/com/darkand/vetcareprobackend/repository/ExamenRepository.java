package com.darkand.vetcareprobackend.repository;
import com.darkand.vetcareprobackend.model.Examen;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface ExamenRepository extends JpaRepository<Examen, Long> {


    Optional<Examen> findByCodigo(String codigo);
}
