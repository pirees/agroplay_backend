package com.project.agroplay.entity;

import java.math.BigDecimal;
import java.math.RoundingMode;

import com.project.agroplay.payment.CalculadoraPagamento;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name = "propriedade")
@Getter
@Setter
@NoArgsConstructor
public class Propriedade extends Cadastro implements CalculadoraPagamento {

    @Column(name = "area_hectares")
    private BigDecimal areaHectares;

    private static final BigDecimal INDICE_TAXA_HECTARE = new BigDecimal("12.50");

    @Override
    public BigDecimal calcularPagamento() {
        BigDecimal area = areaHectares != null ? areaHectares : BigDecimal.ZERO;
        return area.multiply(INDICE_TAXA_HECTARE).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String descricaoPagamento() {
        return "Taxa Territorial: R$ " + INDICE_TAXA_HECTARE + " por hectare. Total: R$ " + calcularPagamento();
    }
}
