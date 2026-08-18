package com.proway.api_gerencia_cartoes.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Modelo de domínio que representa um Cartão de Crédito.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@SuppressWarnings("unused")
public class CartaoCredito {
    private String id;
    private String numeroMascarado;
    private String nomeTitular;
    private BigDecimal limiteTotal;
    private BigDecimal limiteDisponivel;
    private BigDecimal saldoFaturaAtual;
    @Builder.Default
    private List<Compra> compras = new ArrayList<>();
}
