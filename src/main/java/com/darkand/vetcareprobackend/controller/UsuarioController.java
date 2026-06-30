package com.darkand.vetcareprobackend.controller;
import com.darkand.vetcareprobackend.model.Usuario;
import com.darkand.vetcareprobackend.services.UsuarioService;
import org.springframework.core.io.ResourceLoader;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final ResourceLoader resourceLoader;

    public UsuarioController(UsuarioService usuarioService, ResourceLoader resourceLoader) {this.usuarioService = usuarioService;
        this.resourceLoader = resourceLoader;
    }


    @PostMapping
    public ResponseEntity<Usuario> crearUsuario(@RequestBody Usuario usuario){
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioService.crearUsuario(usuario));
    }

    @GetMapping
    public ResponseEntity<List<Usuario>>listarTodos(){
        return ResponseEntity.ok(usuarioService.listarTodo());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Usuario> buscarPorId(@PathVariable Long id){
        return ResponseEntity.ok(usuarioService.buscarPorId(id));
    }

    @GetMapping("/identificacion/{numero}")
    public ResponseEntity <Usuario> buscarPorIdentificacion(@PathVariable String numero){
        return ResponseEntity.ok(usuarioService.buscarPorIdentificacion(numero));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Usuario> actualizar(@PathVariable Long id, @RequestBody Usuario usuario){
        return ResponseEntity.ok(usuarioService.actualizar(id, usuario));
    }

    @DeleteMapping("/{id}")
    public  ResponseEntity<Usuario> eliminar(@PathVariable Long id){
        usuarioService.eliminar(id);
        return  ResponseEntity.noContent().build();
    }




}
