package com.darkand.vetcareprobackend.repository;
import com.darkand.vetcareprobackend.model.Raza;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



@Repository
public interface RazaRepository extends JpaRepository <Raza, Long> {



}
