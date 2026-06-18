package com.project.agroplay.service;

import com.project.agroplay.entity.Laboratorio;
import com.project.agroplay.entity.Produtor;
import com.project.agroplay.mapper.LaboratorioMapper;
import com.project.agroplay.record.LaboratorioAgrupamentoRecord;
import com.project.agroplay.repository.LaboratorioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LaboratorioAgrupamentoServiceTest {

    @Mock private LaboratorioRepository laboratorioRepository;
    @Mock private LaboratorioMapper laboratorioMapper;

    @InjectMocks private LaboratorioService laboratorioService;

    @Test
    void listarAgrupado_quandoMinProdutoresSatisfeito_deveRetornarLaboratorio() {
        Laboratorio lab = criarLaboratorio(1L, "Lab Modelo", 1);

        when(laboratorioRepository.findAllWithProdutores()).thenReturn(List.of(lab));

        List<LaboratorioAgrupamentoRecord> resultado = laboratorioService.listarAgrupado(
                null, null, null, null, null, 1);

        assertThat(resultado).hasSize(1);
        assertThat(resultado.get(0).codigo()).isEqualTo(1L);
        assertThat(resultado.get(0).nome()).isEqualTo("LAB MODELO");
        assertThat(resultado.get(0).quantidadePessoas()).isEqualTo(1);
    }

    @Test
    void listarAgrupado_quandoMinProdutoresNaoSatisfeito_deveExcluirLaboratorio() {
        Laboratorio lab = criarLaboratorio(1L, "Lab Vazio", 0);

        when(laboratorioRepository.findAllWithProdutores()).thenReturn(List.of(lab));

        List<LaboratorioAgrupamentoRecord> resultado = laboratorioService.listarAgrupado(
                null, null, null, null, null, 1);

        assertThat(resultado).isEmpty();
    }

    @Test
    void listarAgrupado_nomeDeveEstarEmMaiusculo() {
        Laboratorio lab = criarLaboratorio(1L, "laboratório modelo 1", 1);

        when(laboratorioRepository.findAllWithProdutores()).thenReturn(List.of(lab));

        List<LaboratorioAgrupamentoRecord> resultado = laboratorioService.listarAgrupado(
                null, null, null, null, null, 1);

        assertThat(resultado.get(0).nome()).isEqualTo("LABORATÓRIO MODELO 1");
    }

    @Test
    void listarAgrupado_deveOrdenarPorQuantidadeDesc() {
        Laboratorio labPequeno = criarLaboratorio(1L, "Lab A", 1);
        Laboratorio labGrande  = criarLaboratorio(2L, "Lab B", 3);

        when(laboratorioRepository.findAllWithProdutores()).thenReturn(List.of(labPequeno, labGrande));

        List<LaboratorioAgrupamentoRecord> resultado = laboratorioService.listarAgrupado(
                null, null, null, null, null, 1);

        assertThat(resultado).extracting(LaboratorioAgrupamentoRecord::codigo)
                .containsExactly(2L, 1L);
    }

    @Test
    void listarAgrupado_filtroObservacoes_deveFiltrarProdutores() {
        Produtor comObs = criarProdutor("contém a palavra chave aqui", null, null);
        Produtor semObs = criarProdutor("texto sem relacao", null, null);

        Laboratorio lab = new Laboratorio();
        lab.setNome("Lab Teste");
        lab.setProdutores(new ArrayList<>(List.of(comObs, semObs)));

        when(laboratorioRepository.findAllWithProdutores()).thenReturn(List.of(lab));

        List<LaboratorioAgrupamentoRecord> resultado = laboratorioService.listarAgrupado(
                null, null, null, null, "chave", 1);

        assertThat(resultado).hasSize(1);
        assertThat(resultado.get(0).quantidadePessoas()).isEqualTo(1);
    }

    @Test
    void listarAgrupado_filtroDataInicial_deveFiltrarProdutoresFora() {
        Instant dentro  = Instant.parse("2026-06-05T00:00:00Z");
        Instant fora    = Instant.parse("2026-05-01T00:00:00Z");
        Instant de      = Instant.parse("2026-06-01T00:00:00Z");

        Produtor prodDentro = criarProdutor("obs", dentro, null);
        Produtor prodFora   = criarProdutor("obs", fora, null);

        Laboratorio lab = new Laboratorio();
        lab.setNome("Lab Teste");
        lab.setProdutores(new ArrayList<>(List.of(prodDentro, prodFora)));

        when(laboratorioRepository.findAllWithProdutores()).thenReturn(List.of(lab));

        List<LaboratorioAgrupamentoRecord> resultado = laboratorioService.listarAgrupado(
                de, null, null, null, null, 1);

        assertThat(resultado.get(0).quantidadePessoas()).isEqualTo(1);
    }

    private Laboratorio criarLaboratorio(Long id, String nome, int qtdProdutores) {
        Laboratorio lab = new Laboratorio();
        lab.setId(id);
        lab.setNome(nome);
        List<Produtor> produtores = new ArrayList<>();
        for (int i = 0; i < qtdProdutores; i++) {
            produtores.add(criarProdutor("obs", null, null));
        }
        lab.setProdutores(produtores);
        return lab;
    }

    private Produtor criarProdutor(String observacoes, Instant dataInicial, Instant dataFinal) {
        Produtor p = new Produtor();
        p.setObservacoes(observacoes);
        p.setDataInicial(dataInicial);
        p.setDataFinal(dataFinal);
        return p;
    }
}
