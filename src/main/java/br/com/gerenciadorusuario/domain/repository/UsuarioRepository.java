package br.com.gerenciadorusuario.domain.repository;

import br.com.gerenciadorusuario.domain.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> getUsuarioByEmail(String email);

    void deleteUsuarioByEmail(String email);
}
