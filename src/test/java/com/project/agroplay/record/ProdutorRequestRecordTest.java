package com.project.agroplay.record;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class ProdutorRequestRecordTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        validator = Validation.buildDefaultValidatorFactory().getValidator();
    }

    @Test
    void quandoDataFinalAposDataInicial_devePassarNaValidacao() {
        ProdutorRequestRecord request = new ProdutorRequestRecord(
                "Nome", null, null,
                Instant.parse("2026-06-01T00:00:00Z"),
                Instant.parse("2026-06-10T00:00:00Z"),
                1L, List.of(1L), "Obs", null
        );

        Set<ConstraintViolation<ProdutorRequestRecord>> violacoes = validator.validate(request);

        assertThat(violacoes).extracting(ConstraintViolation::getMessage)
                .doesNotContain("Data final não pode ser anterior à data inicial");
    }

    @Test
    void quandoDataFinalIgualDataInicial_devePassarNaValidacao() {
        Instant mesmaData = Instant.parse("2026-06-01T00:00:00Z");
        ProdutorRequestRecord request = new ProdutorRequestRecord(
                "Nome", null, null,
                mesmaData, mesmaData,
                1L, List.of(1L), "Obs", null
        );

        Set<ConstraintViolation<ProdutorRequestRecord>> violacoes = validator.validate(request);

        assertThat(violacoes).extracting(ConstraintViolation::getMessage)
                .doesNotContain("Data final não pode ser anterior à data inicial");
    }

    @Test
    void quandoDataFinalAntesDataInicial_deveFalharNaValidacao() {
        ProdutorRequestRecord request = new ProdutorRequestRecord(
                "Nome", null, null,
                Instant.parse("2026-06-10T00:00:00Z"),
                Instant.parse("2026-06-01T00:00:00Z"),
                1L, List.of(1L), "Obs", null
        );

        Set<ConstraintViolation<ProdutorRequestRecord>> violacoes = validator.validate(request);

        assertThat(violacoes).extracting(ConstraintViolation::getMessage)
                .contains("Data final não pode ser anterior à data inicial");
    }

    @Test
    void quandoDataInicialNula_devePassarNaValidacao() {
        ProdutorRequestRecord request = new ProdutorRequestRecord(
                "Nome", null, null,
                null,
                Instant.parse("2026-06-01T00:00:00Z"),
                1L, List.of(1L), "Obs", null
        );

        Set<ConstraintViolation<ProdutorRequestRecord>> violacoes = validator.validate(request);

        assertThat(violacoes).extracting(ConstraintViolation::getMessage)
                .doesNotContain("Data final não pode ser anterior à data inicial");
    }

    @Test
    void quandoDataFinalNula_devePassarNaValidacao() {
        ProdutorRequestRecord request = new ProdutorRequestRecord(
                "Nome", null, null,
                Instant.parse("2026-06-01T00:00:00Z"),
                null,
                1L, List.of(1L), "Obs", null
        );

        Set<ConstraintViolation<ProdutorRequestRecord>> violacoes = validator.validate(request);

        assertThat(violacoes).extracting(ConstraintViolation::getMessage)
                .doesNotContain("Data final não pode ser anterior à data inicial");
    }

    @Test
    void quandoNomeVazio_deveFalharNaValidacao() {
        ProdutorRequestRecord request = new ProdutorRequestRecord(
                "", null, null, null, null,
                1L, List.of(1L), "Obs", null
        );

        Set<ConstraintViolation<ProdutorRequestRecord>> violacoes = validator.validate(request);

        assertThat(violacoes).extracting(ConstraintViolation::getMessage)
                .contains("Nome é obrigatório");
    }
}
