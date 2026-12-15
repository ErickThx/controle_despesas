package com.erick.controle_despesas.Controller;

import com.erick.controle_despesas.Entity.Usuario;
import com.erick.controle_despesas.Service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@SecurityRequirement(name = "basicAuth")
@Tag(name = "Usuários", description = "Operações de gerenciamento de usuários")
@RestController
@RequestMapping("/usuarios")
public class UsuarioController {


    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    //recebe o JSON do usuário, manda o Service validar e salvar, devolve o status 201
    @Operation(summary = "Cadastrar usuário", description = "Cadastra um usuário. O perfil padrão é COMUM. Retorna 201. se algum campo for inválido ou o email já existir, retorna 400")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Usuário cadastrado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos ou e-mail já cadastrado")
    })
    @PostMapping
    public ResponseEntity<Usuario> cadastrar(@RequestBody Usuario usuario){
        Usuario salvo = usuarioService.cadastrar(usuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    // devolve uma lista do registro do  banco de dados como resposta
    @Operation(summary = "Listar usuários", description = "Devolve a lista de todos os usuários cadastrados, sem a senha")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista devolvida com sucesso"),
            @ApiResponse(responseCode = "401", description = "Credenciais ausentes ou inválidas")
    })
    @GetMapping
    public ResponseEntity<List<Usuario>> listarTodos() {
        return ResponseEntity.ok(usuarioService.listarTodos());
    }

    // busca um usuário pelo id; se não existir, volta 404
    @Operation(summary = "Buscar usuário por id", description = "Devolve um usuário pelo id, sem a senha. Se o id não existir, retorna 404")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Usuário encontrado"),
            @ApiResponse(responseCode = "401", description = "Credenciais ausentes ou inválidas"),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> buscarPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(usuarioService.buscarPorId(id));
    }
}
