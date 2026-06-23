package com.darkand.vetcareprobackend.repository;

import com.darkand.vetcareprobackend.model.Especie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository

public interface EspecieRepository extends JpaRepository<Especie, Long> {



}