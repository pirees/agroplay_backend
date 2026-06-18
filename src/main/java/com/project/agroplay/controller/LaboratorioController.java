package com.project.agroplay.controller;

import com.project.agroplay.record.LaboratorioAgrupamentoRecord;
import com.project.agroplay.record.LaboratorioResponseRecord;
import com.project.agroplay.service.LaboratorioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.List;

@RestController
@RequiredArgsConstructor
@Tag(name = "Laboratório", description = "Consulta de Laboratórios")
public class LaboratorioController {

    private final LaboratorioService laboratorioService;

    @GetMapping("/laboratorio")
    @Operation(summary = "Listar todos os laboratórios")
    public ResponseEntity<List<LaboratorioResponseRecord>> listarLaboratorios() {
        return ResponseEntity.ok(laboratorioService.listarTodosLaboratorios());
    }

    @GetMapping("/laboratorio/agrupamento")
    @Operation(summary = "Agrupamento de laboratórios com filtros",
            description = "Retorna laboratórios com quantidade de produtores vinculados e valor de pagamento. O parâmetro minProdutores é obrigatório.")
    public ResponseEntity<List<LaboratorioAgrupamentoRecord>> listarAgrupado(
            @Parameter(description = "Data inicial dos produtores — início do intervalo") @RequestParam(required = false) Instant dataInicialDe,
            @Parameter(description = "Data inicial dos produtores — fim do intervalo")    @RequestParam(required = false) Instant dataInicialAte,
            @Parameter(description = "Data final dos produtores — início do intervalo")   @RequestParam(required = false) Instant dataFinalDe,
            @Parameter(description = "Data final dos produtores — fim do intervalo")      @RequestParam(required = false) Instant dataFinalAte,
            @Parameter(description = "Busca parcial no campo observações")                @RequestParam(required = false) String observacoes,
            @Parameter(description = "Quantidade mínima de produtores vinculados (obrigatório)") @RequestParam int minProdutores) {

        return ResponseEntity.ok(laboratorioService.listarAgrupado(
                dataInicialDe, dataInicialAte, dataFinalDe, dataFinalAte,
                observacoes, minProdutores));
    }
}
