package com.project.agroplay.service;

import com.project.agroplay.entity.Laboratorio;
import com.project.agroplay.entity.Produtor;
import com.project.agroplay.entity.Propriedade;
import com.project.agroplay.exception.EntidadeNaoEncontradaException;
import com.project.agroplay.mapper.ProdutorMapper;
import com.project.agroplay.record.LaboratorioResponseRecord;
import com.project.agroplay.record.ProdutorRequestRecord;
import com.project.agroplay.record.ProdutorResponseRecord;
import com.project.agroplay.repository.LaboratorioRepository;
import com.project.agroplay.repository.ProdutorRepository;
import com.project.agroplay.repository.PropriedadeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProdutorServiceTest {

    @Mock private ProdutorRepository produtorRepository;
    @Mock private PropriedadeRepository propriedadeRepository;
    @Mock private LaboratorioRepository laboratorioRepository;
    @Mock private ProdutorMapper produtorMapper;

    @InjectMocks private ProdutorService produtorService;

    @Test
    void listarTodosProdutores_quandoRepositorioVazio_deveRetornarListaVazia() {
        when(produtorRepository.findAll()).thenReturn(List.of());

        List<ProdutorResponseRecord> resultado = produtorService.listarTodosProdutores();

        assertThat(resultado).isEmpty();
        verify(produtorRepository).findAll();
    }

    @Test
    void listarTodosProdutores_quandoExistemProdutores_deveRetornarLista() {
        Produtor produtor = new Produtor();
        ProdutorResponseRecord record = criarResponseRecord(1L, "Manoel");

        when(produtorRepository.findAll()).thenReturn(List.of(produtor));
        when(produtorMapper.toResponse(produtor)).thenReturn(record);

        List<ProdutorResponseRecord> resultado = produtorService.listarTodosProdutores();

        assertThat(resultado).hasSize(1).containsExactly(record);
    }

    @Test
    void buscarPorId_quandoProdutorExiste_deveRetornarProdutor() {
        Produtor produtor = new Produtor();
        ProdutorResponseRecord record = criarResponseRecord(1L, "Manoel");

        when(produtorRepository.findById(1L)).thenReturn(Optional.of(produtor));
        when(produtorMapper.toResponse(produtor)).thenReturn(record);

        ProdutorResponseRecord resultado = produtorService.buscarPorId(1L);

        assertThat(resultado).isEqualTo(record);
    }

    @Test
    void buscarPorId_quandoProdutorNaoExiste_deveLancarExcecao() {
        when(produtorRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> produtorService.buscarPorId(99L))
                .isInstanceOf(EntidadeNaoEncontradaException.class)
                .hasMessageContaining("99");
    }

    @Test
    void criarProdutor_quandoDadosValidos_deveSalvarERetornarProdutor() {
        ProdutorRequestRecord request = criarRequest(1L, List.of(1L));
        Laboratorio laboratorio = new Laboratorio();
        Propriedade propriedade = new Propriedade();
        Produtor produtorSalvo = new Produtor();
        ProdutorResponseRecord record = criarResponseRecord(1L, "Manoel");

        when(laboratorioRepository.findById(1L)).thenReturn(Optional.of(laboratorio));
        when(propriedadeRepository.findAllById(List.of(1L))).thenReturn(List.of(propriedade));
        when(produtorRepository.save(any(Produtor.class))).thenReturn(produtorSalvo);
        when(produtorMapper.toResponse(produtorSalvo)).thenReturn(record);

        ProdutorResponseRecord resultado = produtorService.criarProdutor(request);

        assertThat(resultado).isEqualTo(record);
        verify(produtorRepository).save(any(Produtor.class));
    }

    @Test
    void criarProdutor_quandoLaboratorioNaoExiste_deveLancarExcecao() {
        ProdutorRequestRecord request = criarRequest(99L, List.of(1L));

        when(laboratorioRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> produtorService.criarProdutor(request))
                .isInstanceOf(EntidadeNaoEncontradaException.class)
                .hasMessageContaining("99");

        verify(produtorRepository, never()).save(any());
    }

    @Test
    void criarProdutor_devePersistirCamposCorretamente() {
        Instant dataInicial = Instant.parse("2026-06-11T12:00:00Z");
        Instant dataFinal = Instant.parse("2026-06-15T18:00:00Z");
        ProdutorRequestRecord request = new ProdutorRequestRecord(
                "Manoel", "123.456.789-00", "Rua Teste, 1",
                dataInicial, dataFinal, 1L, List.of(1L),
                "Observações teste", new BigDecimal("10000.00")
        );
        Laboratorio laboratorio = new Laboratorio();
        Produtor produtorSalvo = new Produtor();

        Propriedade propriedade = new Propriedade();
        when(laboratorioRepository.findById(1L)).thenReturn(Optional.of(laboratorio));
        when(propriedadeRepository.findAllById(List.of(1L))).thenReturn(List.of(propriedade));
        when(produtorRepository.save(any(Produtor.class))).thenReturn(produtorSalvo);
        when(produtorMapper.toResponse(produtorSalvo)).thenReturn(criarResponseRecord(1L, "Manoel"));

        produtorService.criarProdutor(request);

        ArgumentCaptor<Produtor> captor = ArgumentCaptor.forClass(Produtor.class);
        verify(produtorRepository).save(captor.capture());
        Produtor capturado = captor.getValue();
        assertThat(capturado.getNome()).isEqualTo("Manoel");
        assertThat(capturado.getInscricaoFiscal()).isEqualTo("123.456.789-00");
        assertThat(capturado.getDataInicial()).isEqualTo(dataInicial);
        assertThat(capturado.getObservacoes()).isEqualTo("Observações teste");
    }

    @Test
    void atualizarProdutor_quandoProdutorExiste_deveAtualizarERetornarProdutor() {
        Produtor produtorExistente = new Produtor();
        ProdutorRequestRecord request = criarRequest(1L, List.of(1L));
        Laboratorio laboratorio = new Laboratorio();
        Produtor produtorAtualizado = new Produtor();
        ProdutorResponseRecord record = criarResponseRecord(1L, "Manoel Atualizado");

        Propriedade propriedade = new Propriedade();
        when(produtorRepository.findById(1L)).thenReturn(Optional.of(produtorExistente));
        when(laboratorioRepository.findById(1L)).thenReturn(Optional.of(laboratorio));
        when(propriedadeRepository.findAllById(List.of(1L))).thenReturn(List.of(propriedade));
        when(produtorRepository.save(produtorExistente)).thenReturn(produtorAtualizado);
        when(produtorMapper.toResponse(produtorAtualizado)).thenReturn(record);

        ProdutorResponseRecord resultado = produtorService.atualizarProdutor(1L, request);

        assertThat(resultado).isEqualTo(record);
        verify(produtorRepository).save(produtorExistente);
    }

    @Test
    void atualizarProdutor_quandoProdutorNaoExiste_deveLancarExcecao() {
        when(produtorRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> produtorService.atualizarProdutor(99L, criarRequest(1L, List.of(1L))))
                .isInstanceOf(EntidadeNaoEncontradaException.class)
                .hasMessageContaining("99");

        verify(produtorRepository, never()).save(any());
    }

    @Test
    void deletarProdutor_quandoProdutorExiste_deveDeletar() {
        Produtor produtor = new Produtor();
        when(produtorRepository.findById(1L)).thenReturn(Optional.of(produtor));

        produtorService.deletarProdutor(1L);

        verify(produtorRepository).delete(produtor);
    }

    @Test
    void deletarProdutor_quandoProdutorNaoExiste_deveLancarExcecao() {
        when(produtorRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> produtorService.deletarProdutor(99L))
                .isInstanceOf(EntidadeNaoEncontradaException.class)
                .hasMessageContaining("99");

        verify(produtorRepository, never()).delete(any());
    }

    private ProdutorRequestRecord criarRequest(Long laboratorioId, List<Long> propriedadeIds) {
        return new ProdutorRequestRecord(
                "Manoel", "123.456.789-00", "Rua Teste, 1",
                null, null, laboratorioId, propriedadeIds,
                "Observações", null
        );
    }

    private ProdutorResponseRecord criarResponseRecord(Long id, String nome) {
        LaboratorioResponseRecord lab = new LaboratorioResponseRecord(1L, "Lab 1", "11.222.333/0001-44", "Av. Central, 100");
        return new ProdutorResponseRecord(id, nome, null, null, List.of(), lab, "Observações");
    }
}
