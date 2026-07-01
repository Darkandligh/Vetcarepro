package com.darkand.vetcareprobackend.controller;
import com.darkand.vetcareprobackend.model.Examen;
import com.darkand.vetcareprobackend.services.ExamenService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/examen")
public class ExamenController {

    private final ExamenService examenService;

    public ExamenController(ExamenService examenService) {
        this.examenService = examenService;
    }



    @PostMapping
    public ResponseEntity<Examen>crearExamen(@RequestBody Examen examen){
        return ResponseEntity.status(HttpStatus.CREATED).body(examenService.crearExamen(examen));
    }

    @GetMapping
    public  ResponseEntity<List<Examen>> listarTodo(){
        return ResponseEntity.ok(examenService.listarTodo());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Examen> buscarExamenPorId(@PathVariable Long id){
        return ResponseEntity.ok(examenService.buscarExamenPorId(id));
    }

    @GetMapping("/examen/{codigo}")
    public ResponseEntity<Examen> buscarExamenPorCodigo(@PathVariable String codigo){
        return ResponseEntity.ok(examenService.buscarExamenesPorCodigo(codigo));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Examen>actualizar(@PathVariable Long id, @RequestBody Examen examen) {
        return ResponseEntity.ok(examenService.actualizar(id, examen));
    }

    @DeleteMapping("/{id}")
    public  ResponseEntity<Examen>eliminar(@PathVariable Long id){
        examenService.eliminar(id);
        return ResponseEntity.noContent().build();
    }


}
