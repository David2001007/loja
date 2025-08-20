package com.api.loja.controllers;
import java.util.List;
import java.util.UUID;

import com.api.loja.dtos.ProdutoDto;
import com.api.loja.models.ProdutoModel;
import com.api.loja.services.ProdutoService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @GetMapping("meu-get")
    public String metodo1() {
        return "Controller ativado ";
    }

    @PostMapping("/salvar")
    public ResponseEntity<?> salvar(@RequestBody @Valid ProdutoDto produtoDto) {
//        if (bindingResult.hasErrors()) {
//            //return new ResponseEntity<>(bindingResult.getAllErrors(), HttpStatus.BAD_REQUEST);
//            var erros = bindingResult.getFieldErrors().stream().map(fe -> Map.of("mensagem", fe.getDefaultMessage())).toList();
//            return ResponseEntity.badRequest().body(Map.of("erro", erros));
//        }
        ProdutoModel produtoSalvo = produtoService.create(produtoDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(produtoSalvo);

    }

    @GetMapping("/listar")
    public List<ProdutoModel> listar() {
        return produtoService.listar();
    }

    @PostMapping("/editar/{id}")
    public ResponseEntity<?> editar(@RequestBody @Valid ProdutoDto dto, @PathVariable(value = "id") UUID id) {
        try {
            ProdutoModel produtoEditado = produtoService.atualizar(dto, id);
            return ResponseEntity.status(HttpStatus.CREATED).body(produtoEditado);
        } catch (Exception e) {
            //Retorna eror 500 com a mensagem de erro para o front
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erro:" + e.getMessage());
        }
    }

    @PostMapping("/apagar/{id}")
    public ResponseEntity<String> apagar(@PathVariable UUID id) {
        try {
            produtoService.delete(id);
            return ResponseEntity.ok("Produto apagado com sucesso!");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Troque de profissão: " + e.getMessage());
        }
    }

    @GetMapping("/buscar")
    public List<ProdutoModel> buscar(@RequestParam String nomeBusca) {

        return produtoService.buscarPorNome(nomeBusca);

    }
}