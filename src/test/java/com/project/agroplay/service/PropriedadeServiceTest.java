package com.project.agroplay.service;

import com.project.agroplay.entity.Propriedade;
import com.project.agroplay.mapper.PropriedadeMapper;
import com.project.agroplay.record.PropriedadeResponseRecord;
import com.project.agroplay.repository.PropriedadeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PropriedadeServiceTest {

    @Mock private PropriedadeRepository propriedadeRepository;
    @Mock private PropriedadeMapper propriedadeMapper;

    @InjectMocks private PropriedadeService propriedadeService;

    @Test
    void listarTodasPropriedades_quandoRepositorioVazio_deveRetornarListaVazia() {
        when(propriedadeRepository.findAll()).thenReturn(List.of());

        List<PropriedadeResponseRecord> resultado = propriedadeService.listarTodasPropriedades();

        assertThat(resultado).isEmpty();
        verify(propriedadeRepository).findAll();
    }

    @Test
    void listarTodasPropriedades_quandoExistemPropriedades_deveRetornarLista() {
        Propriedade propriedade = new Propriedade();
        PropriedadeResponseRecord record = criarRecord(1L, "Fazenda Sol Nascente");

        when(propriedadeRepository.findAll()).thenReturn(List.of(propriedade));
        when(propriedadeMapper.toResponse(propriedade)).thenReturn(record);

        List<PropriedadeResponseRecord> resultado = propriedadeService.listarTodasPropriedades();

        assertThat(resultado).hasSize(1).containsExactly(record);
    }

    @Test
    void listarTodasPropriedades_deveChamarMapperParaCadaPropriedade() {
        Propriedade prop1 = new Propriedade();
        Propriedade prop2 = new Propriedade();

        when(propriedadeRepository.findAll()).thenReturn(List.of(prop1, prop2));
        when(propriedadeMapper.toResponse(any(Propriedade.class))).thenReturn(criarRecord(1L, "Fazenda"));

        propriedadeService.listarTodasPropriedades();

        verify(propriedadeMapper, times(2)).toResponse(any(Propriedade.class));
    }

    @Test
    void listarTodasPropriedades_deveRetornarListaOrdenadaConfomeRepositorio() {
        Propriedade prop1 = new Propriedade();
        Propriedade prop2 = new Propriedade();
        PropriedadeResponseRecord record1 = criarRecord(1L, "Fazenda A");
        PropriedadeResponseRecord record2 = criarRecord(2L, "Fazenda B");

        when(propriedadeRepository.findAll()).thenReturn(List.of(prop1, prop2));
        when(propriedadeMapper.toResponse(prop1)).thenReturn(record1);
        when(propriedadeMapper.toResponse(prop2)).thenReturn(record2);

        List<PropriedadeResponseRecord> resultado = propriedadeService.listarTodasPropriedades();

        assertThat(resultado).containsExactly(record1, record2);
    }

    private PropriedadeResponseRecord criarRecord(Long id, String nome) {
        return new PropriedadeResponseRecord(id, nome, "123.456.789-00", "Rodovia BR 101, Km 45");
    }
}
