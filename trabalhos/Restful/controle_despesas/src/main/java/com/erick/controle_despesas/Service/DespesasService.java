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

    //POST cria uma despesa nova
    public Despesas cadastrar(Integer usuarioId, Despesas despesas) {

        // o id do usuário vem pela URL e busca o dono e liga à despesa
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado."));
        despesas.setUsuario(usuario);

        validar(despesas);
        return despesasRepository.save(despesas);
    }
    // PUT troca todos os campos da despesa
    public Despesas atualizar(Integer id, Despesas novosDados) {
        Despesas despesas = buscarPorId(id);

        despesas.setDescricao(novosDados.getDescricao());

        despesas.setCategoria(novosDados.getCategoria());

        despesas.setData(novosDados.getData());

        despesas.setValor(novosDados.getValor());

        validar(despesas);
        return despesasRepository.save(despesas);
    }

    // confere os campos obrigatórios usado no cadastrar, PUT e PATCH
    private void validar(Despesas despesas) {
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

    }
    // PATCH troca só os campos que vieram no JSON e mantém os outros
    public Despesas atualizarParcial(Integer id, Despesas novosDados) {
        Despesas despesas = buscarPorId(id);

        if (novosDados.getDescricao() != null) {
            despesas.setDescricao(novosDados.getDescricao());
        }

        if (novosDados.getCategoria() != null) {
            despesas.setCategoria(novosDados.getCategoria());
        }

        if (novosDados.getValor() != null) {
            despesas.setValor(novosDados.getValor());
        }

        if (novosDados.getData() != null) {
            despesas.setData(novosDados.getData());
        }

        validar(despesas);
        return despesasRepository.save(despesas);
    }

    // DELETE apaga a despesa, se o id não existir, o buscarPorId lança status 404
    public void excluir(Integer id) {
        Despesas despesas = buscarPorId(id);

        despesasRepository.delete(despesas);
    }

    // soma o valor de todas as despesas do usuário, se o usuário não existir, volta status 404
    public Double calcularTotal(Integer usuarioId) {

        usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado."));

        List<Despesas> lista = despesasRepository.findByUsuarioId(usuarioId);

        double total = 0;

        for (Despesas d : lista) {
            //soma o valor de d ao total
            total = total + d.getValor();
        }

        return total;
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
