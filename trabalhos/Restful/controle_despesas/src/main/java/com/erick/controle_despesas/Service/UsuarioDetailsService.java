package com.erick.controle_despesas.Service;

import com.erick.controle_despesas.Entity.Usuario;
import com.erick.controle_despesas.Repository.UsuarioRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UsuarioDetailsService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioDetailsService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    // o Spring Security chama este metodo no login busca o usuário pelo email
    // e entrega email, senha embaralhada e perfil para ele conferir
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado"));

        return User.builder()
                .username(usuario.getEmail())
                .password(usuario.getSenha())
                // o perfil ADMIN e COMUM é o que o hasRole do SecurityConfig confere
                .roles(usuario.getPerfil().name())
                .build();
    }
}
