package com.project.agroplay.record;

import java.time.Instant;
import java.util.List;

public record ProdutorResponseRecord(Long id,
                                     String nome,
                                     Instant dataInicial,
                                     Instant dataFinal,
                                     List<PropriedadeResponseRecord> propriedades,
                                     LaboratorioResponseRecord laboratorio,
                                     String observacoes) {
}
