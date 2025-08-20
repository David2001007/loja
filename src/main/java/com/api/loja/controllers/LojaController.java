package com.api.loja.controllers;

import com.api.loja.dtos.LojaDto;
import com.api.loja.models.LojaModel;
import com.api.loja.services.LojaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/lojas")
public class LojaController {
    private final LojaService lojaService;

    public LojaController(LojaService lojaService) {
        this.lojaService = lojaService;
    }

    @PostMapping("/salvar")
    public ResponseEntity<?> salvar(@RequestBody @Valid LojaDto lojaDto) {
        LojaModel lojaSalva = lojaService.create(lojaDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(lojaSalva);
    }

    @GetMapping("/listar")
    public List<LojaModel> listar() {
        return lojaService.listar();
    }

    @PutMapping("/editar/{id}")
    public ResponseEntity<?> editar(@RequestBody @Valid LojaDto dto, @PathVariable UUID id) {
        try {
            LojaModel lojaEditada = lojaService.atualizar(dto, id);
            return ResponseEntity.ok(lojaEditada);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erro: " + e.getMessage());
        }
    }

    @DeleteMapping("/apagar/{id}")
    public ResponseEntity<String> apagar(@PathVariable UUID id) {
        try {
            lojaService.delete(id);
            return ResponseEntity.ok("Loja apagada com sucesso!");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erro: " + e.getMessage());
        }
    }

    @GetMapping("/buscar")
    public List<LojaModel> buscar(@RequestParam String nomeBusca) {
        return lojaService.buscarPorNome(nomeBusca);
    }
}
