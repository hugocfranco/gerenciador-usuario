package br.com.gerenciadorusuario.controller;


import br.com.gerenciadorusuario.domain.model.UsuarioDTO;
import br.com.gerenciadorusuario.domain.model.UsuarioResponse;
import br.com.gerenciadorusuario.domain.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<UsuarioResponse> salvarUsuario(@RequestBody @Valid UsuarioDTO usuario) {
        return ResponseEntity.accepted().body(usuarioService.salvarUsuario(usuario));
    }

    @GetMapping
    public ResponseEntity<UsuarioDTO> recuperarUsuario(@RequestParam String email) {
        return ResponseEntity.ok(usuarioService.recuperarUsuario(email));
    }

    @PatchMapping
    public ResponseEntity<UsuarioResponse> atualizarUsuario(@RequestBody @Valid UsuarioDTO usuario) {
        return ResponseEntity.ok().body(usuarioService.atualizarUsuario(usuario));
    }

    @DeleteMapping
    public ResponseEntity<UsuarioResponse> deletarUsuario(@RequestBody @Valid UsuarioDTO usuario) {
        return ResponseEntity.accepted().body(usuarioService.deletarUsuario(usuario));
    }

    @GetMapping("/lista")
    public ResponseEntity<Page<UsuarioDTO>> recuperarListaUsuarios(@RequestParam(defaultValue = "0") int page,
                                                                   @RequestParam(defaultValue = "10") int size,
                                                                   @RequestParam(defaultValue = "id") String sortBy,
                                                                   @RequestParam(defaultValue = "asc") String sortDir) {
        return ResponseEntity.ok(usuarioService.recuperarListaUsuarios(page, size, sortBy, sortDir));
    }


}
