package com.project.agroplay.entity;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import com.project.agroplay.payment.CalculadoraPagamento;

@Entity
@Table(name = "produtor")
@Getter
@Setter
@NoArgsConstructor
public class Produtor extends Cadastro implements CalculadoraPagamento {

    @Column(name = "data_inicial")
    private Instant dataInicial;

    @Column(name = "data_final")
    private Instant dataFinal;

    @Column(name = "observacoes", nullable = false)
    private String observacoes;

    @Column(name = "faturamentoProducao")
    private BigDecimal faturamentoProducao;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "produtor_propriedade",
            joinColumns = @JoinColumn(name = "produtor_id"),
            inverseJoinColumns = @JoinColumn(name = "propriedade_id")
    )
    private List<Propriedade> propriedades = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "laboratorio_id", nullable = false)
    private Laboratorio laboratorio;

    private static final BigDecimal PERCENTUAL_COMISSAO = new BigDecimal("0.08");
    private static final BigDecimal CEM = new BigDecimal("100");

    @Override
    public BigDecimal calcularPagamento() {
        BigDecimal base = faturamentoProducao != null ? faturamentoProducao : BigDecimal.ZERO;
        return base.multiply(PERCENTUAL_COMISSAO).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String descricaoPagamento() {
        return "Comissão: " + PERCENTUAL_COMISSAO.multiply(CEM) + "% do faturamento bruto. Total: R$ " + calcularPagamento();
    }
}
