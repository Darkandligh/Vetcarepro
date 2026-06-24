package com.darkand.vetcareprobackend.controller;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import com.darkand.vetcareprobackend.model.Especie;
import com.darkand.vetcareprobackend.services.EspecieService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;
import java.util.ResourceBundle;

@RestController
@RequestMapping("/api/especies")
public class EspecieController {

    private final EspecieService especieService;

    public EspecieController(EspecieService especieService){
        this.especieService = especieService;
    }


    @GetMapping
    public ResponseEntity<List<Especie>> listarTodo(){
        return ResponseEntity.ok(especieService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Especie> buscarPorId(@PathVariable Long id){
        return ResponseEntity.ok(especieService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Especie> crearEspecie(@RequestBody Especie especie){
        return ResponseEntity.status(HttpStatus.CREATED).body(especieService.crearEspecie(especie));
    }
    @PutMapping("/{id}")
    public ResponseEntity<Especie> actualizar(@PathVariable Long id, @RequestBody Especie especie){
        return ResponseEntity.ok(especieService.actualizar(id, especie));
    }

    @DeleteMapping("/{id}")
    public  ResponseEntity<Void> eliminar(@PathVariable Long id){
        especieService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

}
