package com.proway.api_gerencia_cartoes.infrastructure.persistence.mongo;

import org.springframework.data.mongodb.repository.MongoRepository;

/**
 * Repositório MongoDB para CartaoCreditoMongo.
 * Fornece operações CRUD básicas herdadas de MongoRepository
 * (save, findById, findAll, deleteById, etc.).
 *
 * Nota: os métodos CRUD não são redeclarados aqui para evitar
 * conflitos de assinatura genérica (que geram avisos de
 * "unchecked operations") com {@link org.springframework.data.repository.CrudRepository}.
 */
public interface CartaoMongoRepository extends MongoRepository<CartaoCreditoMongo, String> {
}

