package com.proway.api_gerencia_cartoes.infrastructure.mapper;

import com.proway.api_gerencia_cartoes.domain.model.CartaoCredito;
import com.proway.api_gerencia_cartoes.domain.model.Compra;
import com.proway.api_gerencia_cartoes.infrastructure.persistence.mongo.CartaoCreditoMongo;
import com.proway.api_gerencia_cartoes.infrastructure.persistence.mongo.CompraMongo;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Mapper para conversão entre entidades de domínio e entidades MongoDB.
 */
@Component
@SuppressWarnings("unused")
public class CartaoMapper {

    /**
     * Converte CartaoCredito (domínio) para CartaoCreditoMongo (persistência).
     * @param domain o cartão de domínio
     * @return o cartão MongoDB
     */
    public CartaoCreditoMongo toMongo(CartaoCredito domain) {
        CartaoCreditoMongo mongo = new CartaoCreditoMongo();
        mongo.setId(domain.getId());
        mongo.setNumeroMascarado(domain.getNumeroMascarado());
        mongo.setNomeTitular(domain.getNomeTitular());
        mongo.setLimiteTotal(domain.getLimiteTotal());
        mongo.setLimiteDisponivel(domain.getLimiteDisponivel());
        mongo.setSaldoFaturaAtual(domain.getSaldoFaturaAtual());
        mongo.setCompras(toMongoCompras(domain.getCompras()));
        return mongo;
    }

    /**
     * Converte CartaoCreditoMongo (persistência) para CartaoCredito (domínio).
     * @param mongo o cartão MongoDB
     * @return o cartão de domínio
     */
    public CartaoCredito toDomain(CartaoCreditoMongo mongo) {
        return CartaoCredito.builder()
                .id(mongo.getId())
                .numeroMascarado(mongo.getNumeroMascarado())
                .nomeTitular(mongo.getNomeTitular())
                .limiteTotal(mongo.getLimiteTotal())
                .limiteDisponivel(mongo.getLimiteDisponivel())
                .saldoFaturaAtual(mongo.getSaldoFaturaAtual())
                .compras(toDomainCompras(mongo.getCompras()))
                .build();
    }

    /**
     * Converte lista de Compra para lista de CompraMongo.
     * @param compras lista de compras de domínio
     * @return lista de compras MongoDB
     */
    private List<CompraMongo> toMongoCompras(List<Compra> compras) {
        if (compras == null) return List.of();
        return compras.stream().map(c -> {
            CompraMongo cm = new CompraMongo();
            cm.setId(c.getId());
            cm.setDescricao(c.getDescricao());
            cm.setValor(c.getValor());
            cm.setDataHora(c.getDataHora());
            cm.setCategoria(c.getCategoria());
            return cm;
        }).toList();
    }

    /**
     * Converte lista de CompraMongo para lista de Compra.
     * @param compras lista de compras MongoDB
     * @return lista de compras de domínio
     */
    private List<Compra> toDomainCompras(List<CompraMongo> compras) {
        if (compras == null) return List.of();
        return compras.stream().map(c ->
                Compra.builder()
                        .id(c.getId())
                        .descricao(c.getDescricao())
                        .valor(c.getValor())
                        .dataHora(c.getDataHora())
                        .categoria(c.getCategoria())
                        .build()
        ).toList();
    }
}
