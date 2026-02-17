package br.com.globo.assinaturas.service;

import br.com.globo.assinaturas.domain.Role;
import br.com.globo.assinaturas.domain.Usuario;
import br.com.globo.assinaturas.exception.UsuarioJaExistenteException;
import br.com.globo.assinaturas.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;

    public static final String USUARIO_JA_CADASTRADO = "Já existe um usuário cadastrado com esse email";

    public Usuario criarUsuario(String nome, String email, String senha) {

        repository.findByEmail(email)
                .ifPresent(u -> {
                    throw new UsuarioJaExistenteException(USUARIO_JA_CADASTRADO);
                });

        log.info("Criando usuario nome={}, email={}", nome, email);

        Usuario usuario = new Usuario();
        usuario.setNome(nome);
        usuario.setEmail(email);
        usuario.setSenha(passwordEncoder.encode(senha));
        usuario.setDataCriacao(LocalDateTime.now());
        usuario.setRole(Role.ROLE_USER);

        return repository.save(usuario);
    }

    public List<Usuario> findAll() {
        return repository.findAll();
    }
}
