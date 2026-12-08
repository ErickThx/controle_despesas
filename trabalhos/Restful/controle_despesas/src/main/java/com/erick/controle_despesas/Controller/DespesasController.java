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

    @GetMapping
    public ResponseEntity<List<Despesas>> listarTodos() {
        return ResponseEntity.ok(despesasService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Despesas> buscarPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(despesasService.buscarPorId(id));
    }

    // o usuarioId vem pela URL porque o @JsonIgnore esconde o usuário no JSON
    @PostMapping("/usuario/{usuarioId}")
    public ResponseEntity<Despesas> cadastrar(@PathVariable Integer usuarioId, @RequestBody Despesas despesas) {
        Despesas salva = despesasService.cadastrar(usuarioId, despesas);
        return ResponseEntity.status(HttpStatus.CREATED).body(salva);
    }
}
