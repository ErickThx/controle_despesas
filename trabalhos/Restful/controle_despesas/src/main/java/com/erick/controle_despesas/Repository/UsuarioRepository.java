package com.erick.controle_despesas.Repository;

import com.erick.controle_despesas.Entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    // o Spring monta a consulta sozinho pelo nome do metodo existByEmail
    boolean existsByEmail(String email);
}
