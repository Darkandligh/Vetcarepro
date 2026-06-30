package com.darkand.vetcareprobackend.controller;
import com.darkand.vetcareprobackend.model.Cliente;
import com.darkand.vetcareprobackend.services.ClienteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService)
    {this.clienteService = clienteService;}

    @PostMapping
    public ResponseEntity<Cliente> crearCliente(@RequestBody Cliente cliente){
        return ResponseEntity.status(HttpStatus.CREATED).body(clienteService.crearCliente(cliente));
    }

    @GetMapping
    public  ResponseEntity<List<Cliente>> listarTodos(){
        return ResponseEntity.ok(clienteService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> buscarPorId(@PathVariable Long id){
        return ResponseEntity.ok(clienteService.listarPorId(id));
    }

    @GetMapping("/identificacion/{numero}")
    public ResponseEntity<Cliente> buscarPorIdentificacion(@PathVariable String numero){
        return ResponseEntity.ok(clienteService.listarPorNumeroDocumento(numero));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cliente> actualizar (@PathVariable Long id, @RequestBody Cliente cliente){
        return  ResponseEntity.ok(clienteService.actualizar(id, cliente));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Cliente> eliminar(@PathVariable Long id){
        clienteService.eliminar(id);
        return  ResponseEntity.noContent().build();
    }

}
