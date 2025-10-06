package br.com.gerenciadorusuario.domain.service;

import br.com.gerenciadorusuario.domain.entity.Usuario;
import br.com.gerenciadorusuario.domain.model.UsuarioDTO;
import br.com.gerenciadorusuario.domain.model.UsuarioResponse;
import br.com.gerenciadorusuario.domain.repository.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioResponse salvarUsuario(UsuarioDTO usuarioDTO) {
        usuarioRepository.save(Usuario.builder()
                .nome(usuarioDTO.getNome())
                .email(usuarioDTO.getEmail())
                .build());

        return UsuarioResponse.builder()
                .sucesso(true)
                .build();
    }

    public UsuarioDTO recuperarUsuario(String email) {
        Optional<Usuario> usuarioOptional = usuarioRepository.getUsuarioByEmail(email);
        return usuarioOptional.map(usuario -> UsuarioDTO.builder()
                .nome(usuario.getNome())
                .email(usuario.getEmail())
                .build()).orElseThrow(() -> new EntityNotFoundException("Nenhum usuario encontrado"));
    }

    public UsuarioResponse atualizarUsuario(UsuarioDTO usuarioDTO) {
        Optional<Usuario> usuarioOptional = usuarioRepository.getUsuarioByEmail(usuarioDTO.getEmail());
        usuarioOptional.ifPresent(usuario -> {
            usuario.setNome(usuarioDTO.getNome());
            usuarioRepository.save(usuario);
        });

        return UsuarioResponse.builder().sucesso(usuarioOptional.isPresent()).build();
    }

    @Transactional
    public UsuarioResponse deletarUsuario(UsuarioDTO usuarioDTO) {
        usuarioRepository.deleteUsuarioByEmail(usuarioDTO.getEmail());
        return UsuarioResponse.builder().sucesso(true).build();
    }

    public Page<UsuarioDTO> recuperarListaUsuarios(int page, int size, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);

        return usuarioRepository.findAll(pageable).map(UsuarioDTO::paraDTO);
    }
}
