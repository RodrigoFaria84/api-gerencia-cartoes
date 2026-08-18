package com.proway.api_gerencia_cartoes.infrastructure.persistence.mongo;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

/**
 * Repositório MongoDB para CartaoCreditoMongo.
 * Fornece operações CRUD básicas herdadas de MongoRepository.
 */
public interface CartaoMongoRepository extends MongoRepository<CartaoCreditoMongo, String> {
    
    /**
     * Salva uma entidade CartaoCreditoMongo.
     * @param entity a entidade a ser salva
     * @return a entidade salva
     */
    @Override
    CartaoCreditoMongo save(CartaoCreditoMongo entity);
    
    /**
     * Busca uma entidade pelo ID.
     * @param id o ID da entidade
     * @return Optional contendo a entidade se encontrada
     */
    @Override
    Optional<CartaoCreditoMongo> findById(String id);
    
    /**
     * Retorna todas as entidades.
     * @return lista de todas as entidades
     */
    @Override
    List<CartaoCreditoMongo> findAll();
    
    /**
     * Deleta uma entidade pelo ID.
     * @param id o ID da entidade a ser deletada
     */
    @Override
    void deleteById(String id);
}
