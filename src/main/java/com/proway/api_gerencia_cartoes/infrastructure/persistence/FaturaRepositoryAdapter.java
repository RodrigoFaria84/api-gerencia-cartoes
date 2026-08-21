package com.proway.api_gerencia_cartoes.infrastructure.persistence;

import com.proway.api_gerencia_cartoes.domain.model.Fatura;
import com.proway.api_gerencia_cartoes.domain.ports.FaturaRepositoryPort;
import com.proway.api_gerencia_cartoes.infrastructure.mapper.FaturaMapper;
import com.proway.api_gerencia_cartoes.infrastructure.persistence.mongo.FaturaMongo;
import com.proway.api_gerencia_cartoes.infrastructure.persistence.mongo.FaturaMongoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Adaptador de repositório para Fatura usando MongoDB.
 * Implementa a porta FaturaRepositoryPort fornecendo acesso aos dados através do MongoRepository.
 */
@Repository
@RequiredArgsConstructor
@SuppressWarnings("unused")
public class FaturaRepositoryAdapter implements FaturaRepositoryPort {

    private final FaturaMongoRepository mongoRepository;
    private final FaturaMapper mapper;

    /**
     * Salva uma fatura no banco de dados.
     * @param fatura a fatura a ser salva
     * @return a fatura salva
     */
    @Override
    public Fatura salvar(Fatura fatura) {
        FaturaMongo doc = mapper.toMongo(fatura);
        FaturaMongo saved = mongoRepository.save(doc);
        return mapper.toDomain(saved);
    }

    /**
     * Busca uma fatura pelo ID.
     * @param id o ID da fatura
     * @return Optional contendo a fatura se encontrada
     */
    @Override
    public Optional<Fatura> buscarPorId(String id) {
        return mongoRepository.findById(id)
                .map(mapper::toDomain);
    }

    /**
     * Busca todas as faturas de um cartão.
     * @param idCartao o ID do cartão
     * @return lista de faturas do cartão
     */
    @Override
    public List<Fatura> buscarPorCartao(String idCartao) {
        return mongoRepository.findByIdCartao(idCartao)
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    /**
     * Remove uma fatura pelo ID.
     * @param id o ID da fatura a ser removida
     */
    @Override
    public void removerPorId(String id) {
        mongoRepository.deleteById(id);
    }
}

