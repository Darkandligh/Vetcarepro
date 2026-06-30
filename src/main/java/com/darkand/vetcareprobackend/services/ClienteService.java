package com.darkand.vetcareprobackend.services;
import com.darkand.vetcareprobackend.model.Cliente;
import com.darkand.vetcareprobackend.repository.ClienteRepository;
import com.darkand.vetcareprobackend.repository.UsuarioRepository;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;


    public ClienteService(ClienteRepository clienteRepository, UsuarioRepository usuarioRepository) {
        this.clienteRepository = clienteRepository;

    }

    public Cliente crearCliente(Cliente cliente){
        cliente.setId(null);
        return  clienteRepository.save(cliente);
    }

    public List<Cliente> listarTodos(){return clienteRepository.findAll();}

    public Cliente listarPorId(Long id){
        return  clienteRepository.findById( id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
    }

    public Cliente listarPorNumeroDocumento(String numeroDocumento){
        return clienteRepository.findByNumeroDocumento(numeroDocumento)
                .orElseThrow(() -> new RuntimeException("Documento no encontrado"));
    }

    public Cliente actualizar (Long id, Cliente cliente){
        Cliente cliente1 = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        cliente1.setNombres(cliente.getNombres());
        cliente1.setApellidos(cliente.getApellidos());
        cliente1.setTipoDocumento(cliente.getTipoDocumento());
        cliente1.setNumeroDocumento(cliente.getNumeroDocumento());
        cliente1.setFecha_Nacimiento(cliente.getFecha_Nacimiento());

        return  clienteRepository.save(cliente1);

    }
    public void eliminar (Long id){clienteRepository.deleteById(id);}

}
