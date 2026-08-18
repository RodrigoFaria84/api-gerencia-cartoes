package com.proway.api_gerencia_cartoes.infrastructure.persistence;

import com.proway.api_gerencia_cartoes.domain.model.CartaoCredito;
import com.proway.api_gerencia_cartoes.domain.ports.CartaoRepositoryPort;
import com.proway.api_gerencia_cartoes.infrastructure.mapper.CartaoMapper;
import com.proway.api_gerencia_cartoes.infrastructure.persistence.mongo.CartaoCreditoMongo;
import com.proway.api_gerencia_cartoes.infrastructure.persistence.mongo.CartaoMongoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Adaptador de repositório para CartaoCredito usando MongoDB.
 * Implementa a porta CartaoRepositoryPort fornecendo acesso aos dados através do MongoRepository.
 */
@Repository
@RequiredArgsConstructor
@SuppressWarnings("unused")
public class CartaoRepositoryAdapter implements CartaoRepositoryPort {

    private final CartaoMongoRepository mongoRepository;
    private final CartaoMapper mapper;

    /**
     * Salva um cartão de crédito no banco de dados.
     * @param cartao o cartão a ser salvo
     * @return o cartão salvo
     */
    @Override
    public CartaoCredito salvar(CartaoCredito cartao) {
        CartaoCreditoMongo doc = mapper.toMongo(cartao);
        CartaoCreditoMongo saved = mongoRepository.save(doc);
        return mapper.toDomain(saved);
    }

    /**
     * Busca um cartão de crédito pelo ID.
     * @param id o ID do cartão
     * @return Optional contendo o cartão se encontrado
     */
    @Override
    public Optional<CartaoCredito> buscarPorId(String id) {
        return mongoRepository.findById(id)
                .map(mapper::toDomain);
    }

    /**
     * Lista todos os cartões de crédito.
     * @return lista de cartões
     */
    @Override
    public List<CartaoCredito> listarTodos() {
        return mongoRepository.findAll()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    /**
     * Remove um cartão de crédito pelo ID.
     * @param id o ID do cartão a ser removido
     */
    @Override
    public void removerPorId(String id) {
        mongoRepository.deleteById(id);
    }
}
