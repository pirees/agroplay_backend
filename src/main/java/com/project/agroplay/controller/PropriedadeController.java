package com.project.agroplay.controller;

import com.project.agroplay.record.PropriedadeResponseRecord;
import com.project.agroplay.service.PropriedadeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@Tag(name = "Propriedade", description = "Consulta de Propriedades")
public class PropriedadeController {

    private final PropriedadeService propriedadeService;

    @GetMapping("/propriedade")
    @Operation(summary = "Listar todas as propriedades")
    public ResponseEntity<List<PropriedadeResponseRecord>> listarPropriedades() {
        return ResponseEntity.ok(propriedadeService.listarTodasPropriedades());
    }
}
