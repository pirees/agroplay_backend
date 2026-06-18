package com.project.agroplay.service;

import com.project.agroplay.entity.Laboratorio;
import com.project.agroplay.mapper.LaboratorioMapper;
import com.project.agroplay.record.LaboratorioResponseRecord;
import com.project.agroplay.repository.LaboratorioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LaboratorioServiceTest {

    @Mock private LaboratorioRepository laboratorioRepository;
    @Mock private LaboratorioMapper laboratorioMapper;

    @InjectMocks private LaboratorioService laboratorioService;

    @Test
    void listarTodosLaboratorios_quandoRepositorioVazio_deveRetornarListaVazia() {
        when(laboratorioRepository.findAll()).thenReturn(List.of());

        List<LaboratorioResponseRecord> resultado = laboratorioService.listarTodosLaboratorios();

        assertThat(resultado).isEmpty();
        verify(laboratorioRepository).findAll();
    }

    @Test
    void listarTodosLaboratorios_quandoExistemLaboratorios_deveRetornarLista() {
        Laboratorio lab = new Laboratorio();
        LaboratorioResponseRecord record = criarRecord(1L, "Laboratório Modelo 1");

        when(laboratorioRepository.findAll()).thenReturn(List.of(lab));
        when(laboratorioMapper.toResponse(lab)).thenReturn(record);

        List<LaboratorioResponseRecord> resultado = laboratorioService.listarTodosLaboratorios();

        assertThat(resultado).hasSize(1).containsExactly(record);
    }

    @Test
    void listarTodosLaboratorios_deveChamarMapperParaCadaLaboratorio() {
        Laboratorio lab1 = new Laboratorio();
        Laboratorio lab2 = new Laboratorio();

        when(laboratorioRepository.findAll()).thenReturn(List.of(lab1, lab2));
        when(laboratorioMapper.toResponse(any(Laboratorio.class))).thenReturn(criarRecord(1L, "Lab"));

        laboratorioService.listarTodosLaboratorios();

        verify(laboratorioMapper, times(2)).toResponse(any(Laboratorio.class));
    }

    private LaboratorioResponseRecord criarRecord(Long id, String nome) {
        return new LaboratorioResponseRecord(id, nome, "11.222.333/0001-44", "Av. Central, 100");
    }
}
