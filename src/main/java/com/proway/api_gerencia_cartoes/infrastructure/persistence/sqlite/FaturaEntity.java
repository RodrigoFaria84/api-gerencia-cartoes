package com.proway.api_gerencia_cartoes.infrastructure.persistence.sqlite;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Entidade JPA para representar uma Fatura no SQLite.
 */
@Entity
@Table(name = "faturas")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@SuppressWarnings("unused")
public class FaturaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String idCartao;
    private LocalDate mesReferencia;
    private BigDecimal valorTotal;
    private boolean paga;

}