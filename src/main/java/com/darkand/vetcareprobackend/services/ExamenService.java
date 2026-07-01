package com.darkand.vetcareprobackend.services;
import com.darkand.vetcareprobackend.model.Examen;
import com.darkand.vetcareprobackend.repository.ExamenRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ExamenService {

    private final ExamenRepository examenRepository;

    public ExamenService(ExamenRepository examenRepository) {
        this.examenRepository = examenRepository;
    }


    public Examen crearExamen(Examen examen) {
        examen.setId(null);
        return examenRepository.save(examen);
    }

    public List<Examen> listarTodo() {
        return examenRepository.findAll();
    }

    public Examen buscarExamenPorId(Long id) {
        return examenRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No se encontro ningun examen por ese ID"));
    }

    public Examen buscarExamenesPorCodigo(String Codigo) {
        return examenRepository.findByCodigo(Codigo)
                .orElseThrow(() -> new RuntimeException("No se encontro el codigo"));
    }

    public Examen actualizar(Long id, Examen examen) {
        Examen examen1 = examenRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No se encontro el examen ingresado"));

        examen1.setCodigo(examen.getCodigo());
        examen1.setNombre(examen.getNombre());
        examen1.setPrecio(examen.getPrecio());
        

        return examenRepository.save(examen1);

    }

    public void eliminar(Long id) {
         examenRepository.deleteById(id);
    }

}
