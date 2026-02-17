package br.com.globo.assinaturas;

import br.com.globo.assinaturas.domain.Role;
import br.com.globo.assinaturas.domain.Usuario;
import br.com.globo.assinaturas.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;
import java.util.Optional;

@EnableScheduling
@EnableCaching
@RequiredArgsConstructor
@SpringBootApplication
public class AssinaturasApplication implements CommandLineRunner {

	private final UsuarioRepository usuarioRepository;
	private final PasswordEncoder passwordEncoder;

	public static void main(String[] args) {
		SpringApplication.run(AssinaturasApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Optional<Usuario> usuarioOptional = usuarioRepository.findByEmail("admin@gmail.com");
		if(usuarioOptional.isEmpty()) {
			Usuario usuario = new Usuario();
			usuario.setNome("Admin");
			usuario.setEmail("admin@gmail.com");
			usuario.setSenha(passwordEncoder.encode("admin123"));
			usuario.setDataCriacao(LocalDateTime.now());
			usuario.setRole(Role.ROLE_ADMIN);

			usuarioRepository.save(usuario);
		}
	}
}
