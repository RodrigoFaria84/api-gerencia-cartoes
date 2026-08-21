package com.proway.api_gerencia_cartoes.infrastructure.mapper;

import com.proway.api_gerencia_cartoes.domain.model.Fatura;
import com.proway.api_gerencia_cartoes.infrastructure.persistence.mongo.FaturaMongo;
import org.springframework.stereotype.Component;

/**
 * Mapper para conversão entre a entidade de domínio Fatura e a entidade MongoDB FaturaMongo.
 */
@Component
@SuppressWarnings("unused")
public class FaturaMapper {

    /**
     * Converte Fatura (domínio) para FaturaMongo (persistência).
     * @param domain a fatura de domínio
     * @return a fatura MongoDB
     */
    public FaturaMongo toMongo(Fatura domain) {
        FaturaMongo mongo = new FaturaMongo();
        mongo.setId(domain.getId());
        mongo.setIdCartao(domain.getIdCartao());
        mongo.setMesReferencia(domain.getMesReferencia());
        mongo.setValorTotal(domain.getValorTotal());
        mongo.setPaga(domain.isPaga());
        return mongo;
    }

    /**
     * Converte FaturaMongo (persistência) para Fatura (domínio).
     * @param mongo a fatura MongoDB
     * @return a fatura de domínio
     */
    public Fatura toDomain(FaturaMongo mongo) {
        return Fatura.builder()
                .id(mongo.getId())
                .idCartao(mongo.getIdCartao())
                .mesReferencia(mongo.getMesReferencia())
                .valorTotal(mongo.getValorTotal())
                .paga(mongo.isPaga())
                .build();
    }
}

