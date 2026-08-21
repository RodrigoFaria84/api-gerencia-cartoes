package com.proway.api_gerencia_cartoes.infrastructure.persistence.mongo;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

@SuppressWarnings("unused")
public interface FaturaMongoRepository extends MongoRepository<FaturaMongo, String> {
    List<FaturaMongo> findByIdCartao(String idCartao);
}

