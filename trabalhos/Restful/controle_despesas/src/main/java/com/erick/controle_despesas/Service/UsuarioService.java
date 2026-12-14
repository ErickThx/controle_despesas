package com.erick.controle_despesas.Service;

import com.erick.controle_despesas.Entity.Perfil;
import com.erick.controle_despesas.Entity.Usuario;
import com.erick.controle_despesas.Exception.RecursoNaoEncontradoException;
import com.erick.controle_despesas.Exception.RegraNegocioException;
import com.erick.controle_despesas.Repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder){
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // valida os campos antes de salvar
    // se algo estiver errado, lança RegraNegocioException
    public Usuario cadastrar(Usuario usuario){
        if (usuario.getNome() == null || usuario.getNome().isBlank()) {
            throw new RegraNegocioException("O nome é obrigatório");
        }

        if (usuario.getEmail() == null || usuario.getEmail().isBlank()) {
            throw new RegraNegocioException("O e-mail é obrigatório");
        }

        // não permite dois usuários com o mesmo e-mail
        if (usuarioRepository.existsByEmail(usuario.getEmail())){
            throw new RegraNegocioException("Já existe um usuário com esse e-mail");
        }

        if (usuario.getSenha() == null || usuario.getSenha().isBlank()) {
            throw new RegraNegocioException("A senha é obrigatória");
        }
        // se o perfil não veio no JSON, define COMUM como padrão
        if (usuario.getPerfil() == null) {
            usuario.setPerfil(Perfil.COMUM);
        }

        // embaralha a senha com BCrypt antes de salvar
        usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));

        return usuarioRepository.save(usuario);
    }
    // devolve a lista de todos os usuarios do banco
    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    // se não achar o id, lança RecursoNaoEncontradoException
    // devolve status 404
    public Usuario buscarPorId(Integer id) {
        return usuarioRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException("Usuario não encontrado"));
    }

}
