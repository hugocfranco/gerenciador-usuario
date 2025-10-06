package br.com.gerenciadorusuario.domain.model;

import br.com.gerenciadorusuario.domain.entity.Usuario;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioDTO {

    @NotBlank(message = "nome é obrigatório")
    private String nome;
    @NotBlank(message = "email é obrigatório")
    @Email(message = "email inválido")
    private String email;

    public static UsuarioDTO paraDTO(Usuario usuario) {
        return UsuarioDTO.builder()
                .nome(usuario.getNome())
                .email(usuario.getEmail())
                .build();
    }
}
