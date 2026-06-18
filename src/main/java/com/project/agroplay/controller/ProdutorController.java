package com.project.agroplay.controller;

import com.project.agroplay.record.ProdutorRequestRecord;
import com.project.agroplay.record.ProdutorResponseRecord;
import com.project.agroplay.service.ProdutorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtor")
@RequiredArgsConstructor
@Tag(name = "Produtor", description = "CRUD completo de Produtores")
public class ProdutorController {

    private final ProdutorService produtorService;

    @GetMapping
    @Operation(summary = "Listar todos os produtores")
    public ResponseEntity<List<ProdutorResponseRecord>> listarTodos() {
        return ResponseEntity.ok(produtorService.listarTodosProdutores());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar produtor por ID",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Produtor encontrado"),
                    @ApiResponse(responseCode = "404", description = "Produtor não encontrado")
            })
    public ResponseEntity<ProdutorResponseRecord> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(produtorService.buscarPorId(id));
    }

    @PostMapping
    @Operation(summary = "Criar novo produtor",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Produtor criado"),
                    @ApiResponse(responseCode = "400", description = "Dados inválidos"),
                    @ApiResponse(responseCode = "404", description = "Laboratório ou propriedade não encontrado")
            })
    public ResponseEntity<ProdutorResponseRecord> criar(@RequestBody @Valid ProdutorRequestRecord request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(produtorService.criarProdutor(request));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar produtor existente",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Produtor atualizado"),
                    @ApiResponse(responseCode = "400", description = "Dados inválidos"),
                    @ApiResponse(responseCode = "404", description = "Produtor não encontrado")
            })
    public ResponseEntity<ProdutorResponseRecord> atualizar(@PathVariable Long id,
                                                             @RequestBody @Valid ProdutorRequestRecord request) {
        return ResponseEntity.ok(produtorService.atualizarProdutor(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar produtor",
            responses = {
                    @ApiResponse(responseCode = "204", description = "Produtor deletado"),
                    @ApiResponse(responseCode = "404", description = "Produtor não encontrado")
            })
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        produtorService.deletarProdutor(id);
        return ResponseEntity.noContent().build();
    }
}
