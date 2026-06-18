package com.project.agroplay.payment;

import java.math.BigDecimal;

public interface CalculadoraPagamento {

    BigDecimal calcularPagamento();

    String descricaoPagamento();
}
