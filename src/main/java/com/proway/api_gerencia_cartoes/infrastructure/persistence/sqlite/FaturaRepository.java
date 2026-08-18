package com.proway.api_gerencia_cartoes.infrastructure.persistence.sqlite;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Repositório JPA para FaturaEntity.
 */
@SuppressWarnings("unused")
public interface FaturaRepository extends JpaRepository<FaturaEntity, Long> {

    /**
     * Busca faturas por ID do cartão.
     * @param idCartao o ID do cartão
     * @return lista de faturas do cartão
     */
    List<FaturaEntity> findByIdCartao(String idCartao);
}
