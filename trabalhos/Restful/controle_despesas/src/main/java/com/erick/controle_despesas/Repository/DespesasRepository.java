package com.erick.controle_despesas.Repository;

import com.erick.controle_despesas.Entity.Despesas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DespesasRepository extends JpaRepository<Despesas, Integer> {
}
