package com.project.agroplay.service;

import com.project.agroplay.entity.Laboratorio;
import com.project.agroplay.entity.Produtor;
import com.project.agroplay.mapper.LaboratorioMapper;
import com.project.agroplay.record.LaboratorioAgrupamentoRecord;
import com.project.agroplay.record.LaboratorioResponseRecord;
import com.project.agroplay.repository.LaboratorioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LaboratorioService {

    private final LaboratorioRepository laboratorioRepository;
    private final LaboratorioMapper laboratorioMapper;

    @Transactional(readOnly = true)
    public List<LaboratorioResponseRecord> listarTodosLaboratorios() {
        return laboratorioRepository.findAll()
                .stream()
                .map(laboratorioMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<LaboratorioAgrupamentoRecord> listarAgrupado(
            Instant dataInicialDe, Instant dataInicialAte,
            Instant dataFinalDe, Instant dataFinalAte,
            String observacoes, int minProdutores) {

        boolean filtroDataInformado = dataInicialDe != null || dataInicialAte != null
                || dataFinalDe != null || dataFinalAte != null;

        return laboratorioRepository.findAllWithProdutores()
                .stream()
                .map(lab -> {
                    List<Produtor> produtoresFiltrados = filtrarProdutores(
                            lab.getProdutores(), dataInicialDe, dataInicialAte,
                            dataFinalDe, dataFinalAte, observacoes);
                    return new AgrupamentoEntry(lab, produtoresFiltrados);
                })
                .filter(e -> e.produtores().size() >= minProdutores)
                .sorted(ordenacao(filtroDataInformado))
                .map(e -> new LaboratorioAgrupamentoRecord(
                        e.lab().getId(),
                        e.lab().getNome().toUpperCase(),
                        e.produtores().size(),
                        e.lab().calcularPagamentoPara(e.produtores().size())
                ))
                .toList();
    }

    private List<Produtor> filtrarProdutores(List<Produtor> produtores,
                                              Instant dataInicialDe, Instant dataInicialAte,
                                              Instant dataFinalDe, Instant dataFinalAte,
                                              String observacoes) {
        return produtores.stream()
                .filter(p -> dataInicialDe == null || (p.getDataInicial() != null && !p.getDataInicial().isBefore(dataInicialDe)))
                .filter(p -> dataInicialAte == null || (p.getDataInicial() != null && !p.getDataInicial().isAfter(dataInicialAte)))
                .filter(p -> dataFinalDe == null || (p.getDataFinal() != null && !p.getDataFinal().isBefore(dataFinalDe)))
                .filter(p -> dataFinalAte == null || (p.getDataFinal() != null && !p.getDataFinal().isAfter(dataFinalAte)))
                .filter(p -> observacoes == null || observacoes.isBlank() ||
                        (p.getObservacoes() != null && p.getObservacoes().toLowerCase().contains(observacoes.toLowerCase())))
                .toList();
    }

    private Comparator<AgrupamentoEntry> ordenacao(boolean filtroDataInformado) {
        Comparator<AgrupamentoEntry> porQuantidade =
                Comparator.comparingInt((AgrupamentoEntry e) -> e.produtores().size()).reversed();

        if (!filtroDataInformado) return porQuantidade;

        Comparator<AgrupamentoEntry> porDataInicial = Comparator.comparing(
                e -> e.produtores().stream()
                        .map(Produtor::getDataInicial)
                        .filter(d -> d != null)
                        .min(Instant::compareTo)
                        .orElse(Instant.MAX)
        );

        return porQuantidade.thenComparing(porDataInicial);
    }

    private record AgrupamentoEntry(Laboratorio lab, List<Produtor> produtores) {}
}
