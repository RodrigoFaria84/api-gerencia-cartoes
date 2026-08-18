package com.proway.api_gerencia_cartoes.infrastructure.persistence.mongo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.util.List;

/**
 * Entidade MongoDB para representar um CartaoCredito.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "cartoes")
@SuppressWarnings("unused")
public class CartaoCreditoMongo {

    @Id
    private String id;
    private String numeroMascarado;
    private String nomeTitular;
    private BigDecimal limiteTotal;
    private BigDecimal limiteDisponivel;
    private BigDecimal saldoFaturaAtual;
    private List<CompraMongo> compras;
}
