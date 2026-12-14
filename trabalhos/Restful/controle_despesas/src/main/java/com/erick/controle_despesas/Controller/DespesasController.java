package com.erick.controle_despesas.Controller;


import com.erick.controle_despesas.Entity.Despesas;
import com.erick.controle_despesas.Service.DespesasService;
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
@Tag(name = "Despesas", description = "Operações de gerenciamento de despesas")
@RestController
@RequestMapping("/despesas")
public class DespesasController {

    private final DespesasService despesasService;

    public DespesasController(DespesasService despesasService){
        this.despesasService = despesasService;
    }

    // devolve uma lista do registro do  banco de dados como resposta
    @Operation(summary = "Listar despesas", description = "Devolve a lista de todas as despesas cadastradas")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista devolvida com sucesso"),
            @ApiResponse(responseCode = "401", description = "Credenciais ausentes ou inválidas")
    })
    @GetMapping
    public ResponseEntity<List<Despesas>> listarTodos() {
        return ResponseEntity.ok(despesasService.listarTodos());
    }

    //busca uma despesa pelo id, caso nao exista, devolve o status 404
    @Operation(summary = "Buscar despesa por id", description = "Devolve uma despesa pelo id. Se o id não existir, retorna 404")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Despesa encontrada"),
            @ApiResponse(responseCode = "401", description = "Credenciais ausentes ou inválidas"),
            @ApiResponse(responseCode = "404", description = "Despesa não encontrada")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Despesas> buscarPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(despesasService.buscarPorId(id));
    }

    //o @JsonIgnore impede de mandar o usuário no JSON
    // e o id vai pela URL e o Service busca o dono no banco, devolve o status 201
    @Operation(summary = "Cadastrar despesa", description = "Cadastra uma despesa para o usuário informado na URL. Retorna 201. se algum campo for inválido, retorna 400")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Despesa cadastrada com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "401", description = "Credenciais ausentes ou inválidas"),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    })
    @PostMapping("/usuario/{usuarioId}")
    public ResponseEntity<Despesas> cadastrar(@PathVariable Integer usuarioId, @RequestBody Despesas despesas) {
        Despesas salva = despesasService.cadastrar(usuarioId, despesas);
        return ResponseEntity.status(HttpStatus.CREATED).body(salva);
    }

    @Operation(summary = "Atualizar despesa", description = "Troca todos os campos da despesa PUT. Retorna 404 se o id não existir")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Despesa atualizada com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "401", description = "Credenciais ausentes ou inválidas"),
            @ApiResponse(responseCode = "404", description = "Despesa não encontrada")
    })
    @PutMapping("/{id}")
    public ResponseEntity<Despesas> atualizar(@PathVariable Integer id, @RequestBody Despesas despesas) {
        Despesas atualizada = despesasService.atualizar(id, despesas);
            return ResponseEntity.ok(atualizada);
    }

    @Operation(summary = "Atualizar despesa parcialmente", description = "Troca só os campos enviados PATCH e mantém os outros. Retorna 404 se o id não existir")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Despesa atualizada com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "401", description = "Credenciais ausentes ou inválidas"),
            @ApiResponse(responseCode = "404", description = "Despesa não encontrada")
    })
    @PatchMapping("/{id}")
    public ResponseEntity<Despesas> atualizarParcial(@PathVariable Integer id, @RequestBody Despesas despesas) {
        Despesas atualizada = despesasService.atualizarParcial(id, despesas);
        return ResponseEntity.ok(atualizada);
    }

    @Operation(summary = "Excluir despesa", description = "Exclui a despesa pelo id. Retorna status 204. se o id não existir, retorna 404")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Despesa excluída com sucesso"),
            @ApiResponse(responseCode = "401", description = "Credenciais ausentes ou inválidas"),
            @ApiResponse(responseCode = "403", description = "Apenas o perfil ADMIN pode excluir"),
            @ApiResponse(responseCode = "404", description = "Despesa não encontrada")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Integer id) {
        despesasService.excluir(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Total de despesas do usuário", description = "Soma o valor de todas as despesas do usuário. Retorna 404 se o usuário não existir")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Total calculado com sucesso"),
            @ApiResponse(responseCode = "401", description = "Credenciais ausentes ou inválidas"),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    })
    @GetMapping("/usuario/{usuarioId}/total")
    public ResponseEntity<Double> total(@PathVariable Integer usuarioId) {
        return ResponseEntity.ok(despesasService.calcularTotal(usuarioId));
    }
}
