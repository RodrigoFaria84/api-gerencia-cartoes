package com.proway.api_gerencia_cartoes.domain.ports;

import com.proway.api_gerencia_cartoes.domain.model.CartaoCredito;

import java.util.List;
import java.util.Optional;

/**
 * Porta de Repositório que define as operações de persistência para CartaoCredito.
 * Implementação desta interface fornece acesso aos dados.
 */
@SuppressWarnings("unused")
public interface CartaoRepositoryPort {

    /**
     * Salva um cartão de crédito.
     * @param cartao o cartão a ser salvo
     * @return o cartão salvo
     */
    CartaoCredito salvar(CartaoCredito cartao);

    /**
     * Busca um cartão pelo ID.
     * @param id o ID do cartão
     * @return Optional contendo o cartão se encontrado
     */
    Optional<CartaoCredito> buscarPorId(String id);

    /**
     * Lista todos os cartões.
     * @return lista de cartões
     */
    List<CartaoCredito> listarTodos();

    /**
     * Remove um cartão pelo ID.
     * @param id o ID do cartão a ser removido
     */
    void removerPorId(String id);
}
