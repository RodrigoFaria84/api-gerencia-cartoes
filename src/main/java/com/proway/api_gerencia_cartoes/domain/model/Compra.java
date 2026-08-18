package com.proway.api_gerencia_cartoes.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Modelo de domínio que representa uma Compra.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@SuppressWarnings("unused")
public class Compra {
    private String id;
    private String descricao;
    private BigDecimal valor;
    private LocalDateTime dataHora;
    private String categoria;
}
