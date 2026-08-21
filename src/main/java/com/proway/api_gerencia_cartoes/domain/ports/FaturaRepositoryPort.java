package com.proway.api_gerencia_cartoes.domain.ports;

import com.proway.api_gerencia_cartoes.domain.model.Fatura;

import java.util.List;
import java.util.Optional;

/**
 * Porta de Repositório que define as operações de persistência para Fatura.
 * Implementação desta interface fornece acesso aos dados.
 */
@SuppressWarnings("unused")
public interface FaturaRepositoryPort {

    /**
     * Salva uma fatura.
     * @param fatura a fatura a ser salva
     * @return a fatura salva
     */
    Fatura salvar(Fatura fatura);

    /**
     * Busca uma fatura pelo ID.
     * @param id o ID da fatura
     * @return Optional contendo a fatura se encontrada
     */
    Optional<Fatura> buscarPorId(String id);

    /**
     * Busca todas as faturas de um cartão.
     * @param idCartao o ID do cartão
     * @return lista de faturas do cartão
     */
    List<Fatura> buscarPorCartao(String idCartao);

    /**
     * Remove uma fatura pelo ID.
     * @param id o ID da fatura a ser removida
     */
    void removerPorId(String id);
}

