package com.darkand.vetcareprobackend.controller;
import com.darkand.vetcareprobackend.model.Raza;
import com.darkand.vetcareprobackend.services.RazaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/razas")
public class RazaController {

    private final RazaService razaService;
    public RazaController(RazaService razaService) {this.razaService = razaService;}

    @GetMapping
    public ResponseEntity<List<Raza>> listarTodos(){
        return ResponseEntity.ok(razaService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Raza> buscarPorId(@PathVariable Long id){
        return ResponseEntity.ok(razaService.buscarPorId(id));
    }

    @PostMapping
    public  ResponseEntity<Raza> crearRaza(@RequestBody Raza raza){
        return ResponseEntity.status(HttpStatus.CREATED).body(razaService.crearRaza(raza));
    }
    @PutMapping("/{id}")
    public ResponseEntity<Raza> actualizar(@PathVariable Long id, @RequestBody Raza raza){
        return ResponseEntity.ok(razaService.actualizar(id, raza));
    }
    @DeleteMapping("/{id}")
    public  ResponseEntity<Void>eliminar(@PathVariable Long id){
        razaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }




}
