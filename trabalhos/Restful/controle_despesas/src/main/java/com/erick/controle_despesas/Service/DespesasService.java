package com.erick.controle_despesas.Service;


import com.erick.controle_despesas.Entity.Despesas;
import com.erick.controle_despesas.Entity.Usuario;
import com.erick.controle_despesas.Exception.RecursoNaoEncontradoException;
import com.erick.controle_despesas.Exception.RegraNegocioException;
import com.erick.controle_despesas.Repository.DespesasRepository;
import com.erick.controle_despesas.Repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DespesasService {

    private final DespesasRepository despesasRepository;
    private final UsuarioRepository usuarioRepository;

    public DespesasService(DespesasRepository despesasRepository, UsuarioRepository usuarioRepository){ this.despesasRepository = despesasRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public Despesas cadastrar(Integer usuarioId, Despesas despesas) {

        // o id do usuário vem pela URL e busca o dono e liga à despesa
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado."));
        despesas.setUsuario(usuario);

        if (despesas.getDescricao() == null || despesas.getDescricao().isBlank()) {
           throw new RegraNegocioException("A descrição é obrigatória.");
        }

        if (despesas.getCategoria() == null || despesas.getCategoria().isBlank()) {
            throw new RegraNegocioException("A categoria é obrigatória.");
        }

        if (despesas.getData() == null) {
            throw new RegraNegocioException("A data é obrigatória.");
        }

        if (despesas.getValor() == null || despesas.getValor() <= 0){
            throw new RegraNegocioException("O valor deve ser maior que zero.");
        }

        return despesasRepository.save(despesas);
    }

    public List<Despesas> listarTodos(){
        return despesasRepository.findAll();
    }

    public Despesas buscarPorId(Integer id) {
        return despesasRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException("Despesa não encontrada"));
    }

}
