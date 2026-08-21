package com.proway.api_gerencia_cartoes.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Modelo de domínio que representa uma Fatura de cartão de crédito.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@SuppressWarnings("unused")
public class Fatura {
    private String id;
    private String idCartao;
    private LocalDate mesReferencia;
    private BigDecimal valorTotal;
    private boolean paga;
}

