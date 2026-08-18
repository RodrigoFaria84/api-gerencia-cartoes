package com.proway.api_gerencia_cartoes.interfaceadapters.web.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO para representação de Compra na API.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@SuppressWarnings("unused")
public class CompraDTO {
    private String id;
    private String descricao;
    private BigDecimal valor;
    private LocalDateTime dataHora;
    private String categoria;
}
