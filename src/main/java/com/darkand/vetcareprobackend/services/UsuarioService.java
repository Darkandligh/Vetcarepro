package com.darkand.vetcareprobackend.services;
import com.darkand.vetcareprobackend.model.Usuario;
import com.darkand.vetcareprobackend.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;}


    public Usuario crearUsuario (Usuario usuario){
        usuario.setId(null);
        return usuarioRepository.save(usuario);
    }

    public List<Usuario> listarTodo() {
        return usuarioRepository.findAll();
    }

    public Usuario buscarPorId(Long id){
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No existe el id"));
    }

    public Usuario buscarPorIdentificacion (String numeroDocumento){
        return usuarioRepository.findByNumeroDocumento(numeroDocumento)
                .orElseThrow(() -> new RuntimeException("No existe  id"));

    }

    public Usuario actualizar (Long id, Usuario usuario){
        Usuario usuario1 = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No existe a id"));
        usuario1.setNombre(usuario.getNombre());
        usuario1.setApellido(usuario.getApellido());
        usuario1.setEmail(usuario.getEmail());
        usuario1.setPasswordHash(usuario.getPasswordHash());
        usuario1.setTipoDocumento(usuario.getTipoDocumento());
        usuario1.setNumeroDocumento(usuario.getNumeroDocumento());
        usuario1.setRol(usuario.getRol());

        return usuarioRepository.save(usuario1);

    }

    public void  eliminar (Long id) {usuarioRepository.deleteById(id);}





    }





