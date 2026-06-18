package com.project.agroplay.record;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public record ProdutorRequestRecord(
        @NotBlank(message = "Nome é obrigatório") String nome,
        String inscricaoFiscal,
        String endereco,
        Instant dataInicial,
        Instant dataFinal,
        @NotNull(message = "Laboratório é obrigatório") Long laboratorioId,
        @NotEmpty(message = "Pelo menos uma propriedade é obrigatória") List<Long> propriedadeIds,
        @NotBlank(message = "Observações é obrigatório") String observacoes,
        BigDecimal faturamentoProducao
) {
    @AssertTrue(message = "Data final não pode ser anterior à data inicial")
    public boolean isDataFinalValida() {
        if (dataInicial == null || dataFinal == null) return true;
        return !dataFinal.isBefore(dataInicial);
    }
}
