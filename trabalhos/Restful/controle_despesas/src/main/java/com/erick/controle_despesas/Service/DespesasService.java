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

    // injeção por construtor, o Spring entrega os dois repository prontos
    public DespesasService(DespesasRepository despesasRepository, UsuarioRepository usuarioRepository){ this.despesasRepository = despesasRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public Despesas cadastrar(Integer usuarioId, Despesas despesas) {

        // o id do usuário vem pela URL e busca o dono e liga à despesa
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado."));
        despesas.setUsuario(usuario);

        // confere os campos obrigatórios, se algum falhar, lança RegraNegocioException,
        // status400 e nada é salvo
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

    // devolve a lista de todas as despesas do banco
    public List<Despesas> listarTodos(){
        return despesasRepository.findAll();
    }

    // busca a despesa pelo id, se não existir, lança RecursoNaoEncontradoException, status 404
    public Despesas buscarPorId(Integer id) {
        return despesasRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException("Despesa não encontrada"));
    }

}
