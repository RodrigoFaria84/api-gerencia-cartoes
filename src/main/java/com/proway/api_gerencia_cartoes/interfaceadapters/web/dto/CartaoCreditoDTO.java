package com.proway.api_gerencia_cartoes.interfaceadapters.web.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

/**
 * DTO para representação de CartaoCredito na API.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@SuppressWarnings("unused")
public class CartaoCreditoDTO {
    private String id;
    private String numeroMascarado;
    private String nomeTitular;
    private BigDecimal limiteTotal;
    private BigDecimal limiteDisponivel;
    private BigDecimal saldoFaturaAtual;
    private List<CompraDTO> compras;
}