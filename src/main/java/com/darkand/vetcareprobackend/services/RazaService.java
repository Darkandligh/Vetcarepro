package com.darkand.vetcareprobackend.services;
import com.darkand.vetcareprobackend.model.Raza;
import com.darkand.vetcareprobackend.repository.RazaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RazaService {

    private final RazaRepository razaRepository;

    public RazaService(RazaRepository razaRepository) {
        this.razaRepository = razaRepository;
    }

    public List<Raza> listarTodos(){
        return razaRepository.findAll();
    }

    public Raza buscarPorId(Long id){
        return razaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No se encontro la id relacionado"));
    }
    public Raza crearRaza(Raza raza){
        raza.setId(null);
        return razaRepository.save(raza);
    }
    public Raza actualizar (Long id, Raza raza){
        Raza raza1 = razaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No se encontro el id ingresado"));


        raza1.setNombre(raza.getNombre());
        raza1.setEspecie(raza.getEspecie());
        return razaRepository.save(raza1);
    }
    public void eliminar(Long id){
        razaRepository.deleteById(id);
    }



}
