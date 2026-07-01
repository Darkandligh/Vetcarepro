package com.darkand.vetcareprobackend.services;
import com.darkand.vetcareprobackend.model.Medicamento;
import com.darkand.vetcareprobackend.repository.MedicamentoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MedicamentoService {

    private final MedicamentoRepository medicamentoRepository;

    public MedicamentoService(MedicamentoRepository medicamentoRepository) {
        this.medicamentoRepository = medicamentoRepository;
    }

    public Medicamento crearMedicamento (Medicamento medicamento){
        medicamento.setId(null);
        return  medicamentoRepository.save(medicamento);
    }

    public List<Medicamento> listarTodo(){
        return medicamentoRepository.findAll();
    }

    public Medicamento listarPorId(Long id){
        return  medicamentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Medicamento no encontrado"));
    }

    public Medicamento listarPorCodigo(String Codigo){
        return medicamentoRepository.findByCodigo(Codigo)
                .orElseThrow(()-> new RuntimeException("Codigo no encontrado"));
    }

    public Medicamento actualizar   (Long id, Medicamento medicamento){
        Medicamento medicamento1 = medicamentoRepository.findById(id)
                .orElseThrow(() -> new  RuntimeException("Medicamento no encontrado"));

        medicamento1.setCodigo(medicamento.getCodigo());
        medicamento1.setNombre(medicamento.getNombre());
        medicamento1.setCantidad(medicamento.getCantidad());
        medicamento1.setPrecio(medicamento.getPrecio());

        return  medicamentoRepository.save(medicamento1);
    }
    public void eliminar(Long id){
        medicamentoRepository.deleteById(id);
    }

}
