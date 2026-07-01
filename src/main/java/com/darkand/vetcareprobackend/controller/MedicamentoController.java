package com.darkand.vetcareprobackend.controller;


import com.darkand.vetcareprobackend.model.Medicamento;
import com.darkand.vetcareprobackend.services.MedicamentoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medicamento")
public class MedicamentoController {

    private final MedicamentoService medicamentoService;

    public  MedicamentoController(MedicamentoService medicamentoService) {
        this.medicamentoService = medicamentoService;
    }




    @PostMapping
    public ResponseEntity<Medicamento> crearMedicamento(@RequestBody Medicamento medicamento){
        return ResponseEntity.status(HttpStatus.CREATED).body(medicamentoService.crearMedicamento(medicamento));
    }

    @GetMapping
    public ResponseEntity<List<Medicamento>> listarTodo(){
        return ResponseEntity.ok(medicamentoService.listarTodo());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Medicamento>listarPorId(@PathVariable Long id){
        return ResponseEntity.ok(medicamentoService.listarPorId(id));
    }

    @GetMapping("/medicamento/{codigo}")
    public ResponseEntity<Medicamento> listarPorCodigo(@PathVariable String Codigo){
        return ResponseEntity.ok(medicamentoService.listarPorCodigo(Codigo));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Medicamento> actualizar(@PathVariable Long id, @RequestBody Medicamento medicamento){
        return ResponseEntity.ok(medicamentoService.actualizar(id, medicamento));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Medicamento> eliminar(@PathVariable Long id){
        medicamentoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }


}
