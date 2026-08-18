package com.proway.api_gerencia_cartoes.infrastructure.persistence.mongo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entidade MongoDB para representar uma Compra.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@SuppressWarnings("unused")
public class CompraMongo {
    private String id;
    private String descricao;
    private BigDecimal valor;
    private LocalDateTime dataHora;
    private String categoria;
}
