package com.proway.api_gerencia_cartoes.infrastructure.persistence.mongo;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Entidade MongoDB para representar uma Fatura.
 */
@Document(collection = "faturas")
public class FaturaMongo {

    @Id
    private String id;

    private String idCartao;
    private LocalDate mesReferencia;
    private BigDecimal valorTotal;
    private boolean paga;

    public FaturaMongo() { }

    public FaturaMongo(String id, String idCartao, LocalDate mesReferencia, BigDecimal valorTotal, boolean paga) {
        this.id = id;
        this.idCartao = idCartao;
        this.mesReferencia = mesReferencia;
        this.valorTotal = valorTotal;
        this.paga = paga;
    }

    // getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getIdCartao() { return idCartao; }
    public void setIdCartao(String idCartao) { this.idCartao = idCartao; }
    public LocalDate getMesReferencia() { return mesReferencia; }
    public void setMesReferencia(LocalDate mesReferencia) { this.mesReferencia = mesReferencia; }
    public BigDecimal getValorTotal() { return valorTotal; }
    public void setValorTotal(BigDecimal valorTotal) { this.valorTotal = valorTotal; }
    public boolean isPaga() { return paga; }
    public void setPaga(boolean paga) { this.paga = paga; }
}

