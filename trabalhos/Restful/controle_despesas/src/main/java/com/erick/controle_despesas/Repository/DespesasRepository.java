package com.erick.controle_despesas.Repository;

import com.erick.controle_despesas.Entity.Despesas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DespesasRepository extends JpaRepository<Despesas, Integer> {

    // o Spring monta a consulta pelo nome e busca as despesas do usuário com esse id
    List<Despesas> findByUsuarioId(Integer usuarioId);
}
