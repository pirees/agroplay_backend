package com.project.agroplay.record;

import java.math.BigDecimal;

public record LaboratorioAgrupamentoRecord(
        Long codigo,
        String nome,
        int quantidadePessoas,
        BigDecimal valorPagamento
) {
}
