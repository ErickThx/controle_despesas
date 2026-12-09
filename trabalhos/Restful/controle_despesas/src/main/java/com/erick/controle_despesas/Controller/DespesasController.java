package com.erick.controle_despesas.Controller;


import com.erick.controle_despesas.Entity.Despesas;
import com.erick.controle_despesas.Service.DespesasService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/despesas")
public class DespesasController {

    private final DespesasService despesasService;

    public DespesasController(DespesasService despesasService){
        this.despesasService = despesasService;
    }

    // devolve uma lista do registro do  banco de dados como resposta
    @GetMapping
    public ResponseEntity<List<Despesas>> listarTodos() {
        return ResponseEntity.ok(despesasService.listarTodos());
    }

    //busca uma despesa pelo id, caso nao exista, devolve o status 404
    @GetMapping("/{id}")
    public ResponseEntity<Despesas> buscarPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(despesasService.buscarPorId(id));
    }

    //o @JsonIgnore impede de mandar o usuário no JSON
    // e o id vai pela URL e o Service busca o dono no banco, devolve o status 201
    @PostMapping("/usuario/{usuarioId}")
    public ResponseEntity<Despesas> cadastrar(@PathVariable Integer usuarioId, @RequestBody Despesas despesas) {
        Despesas salva = despesasService.cadastrar(usuarioId, despesas);
        return ResponseEntity.status(HttpStatus.CREATED).body(salva);
    }
}
