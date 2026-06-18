package com.project.agroplay.entity;

import com.project.agroplay.payment.CalculadoraPagamento;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "laboratorio")
@Getter
@Setter
@NoArgsConstructor
public class Laboratorio extends Cadastro implements CalculadoraPagamento {

    @OneToMany(mappedBy = "laboratorio")
    private List<Produtor> produtores = new ArrayList<>();

    private static final BigDecimal TAXA_OPERACIONAL_BASE = new BigDecimal("500.00");
    private static final BigDecimal ADICIONAL_POR_PRODUTOR = new BigDecimal("35.00");

    @Override
    public BigDecimal calcularPagamento() {
        return calcularPagamentoPara(produtores != null ? produtores.size() : 0);
    }

    public BigDecimal calcularPagamentoPara(int qtdProdutores) {
        BigDecimal adicional = ADICIONAL_POR_PRODUTOR.multiply(BigDecimal.valueOf(qtdProdutores));
        return TAXA_OPERACIONAL_BASE.add(adicional).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String descricaoPagamento() {
        return "Taxa Operacional: R$ " + TAXA_OPERACIONAL_BASE + " + R$ " + ADICIONAL_POR_PRODUTOR + " por produtor. Total: R$ " + calcularPagamento();
    }
}
