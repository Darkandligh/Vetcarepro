package com.darkand.vetcareprobackend.services;


import com.darkand.vetcareprobackend.model.Especie;
import com.darkand.vetcareprobackend.repository.EspecieRepository;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class EspecieService {

    private  final EspecieRepository especieRepository;

    public EspecieService(EspecieRepository especieRepository){

        this.especieRepository = especieRepository;
    }

    public List<Especie> listarTodos(){
        return especieRepository.findAll();
    }

    public Especie buscarPorId(Long id){
        return especieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No se encontro nada relacionado a ese ID"));
    }


    public Especie  crearEspecie(Especie especie){
        especie.setId(null);
        return especieRepository.save(especie);
    }

    public Especie actualizar(Long id, Especie especie){
        Especie existente = especieRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("No se encontro el id ingresado"));

        existente.setNombre(especie.getNombre());
        return especieRepository.save(existente);
    }


    public void eliminar(Long id){

        especieRepository.deleteById(id);
    }




}
