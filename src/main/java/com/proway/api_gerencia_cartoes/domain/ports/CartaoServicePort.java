package com.proway.api_gerencia_cartoes.domain.ports;

import com.proway.api_gerencia_cartoes.domain.model.CartaoCredito;
import com.proway.api_gerencia_cartoes.domain.model.Compra;

import java.math.BigDecimal;
import java.util.List;

/**
 * Porta de Serviço que define as operações de negócio para CartaoCredito.
 * Implementação desta interface fornece a lógica de negócio.
 */
@SuppressWarnings("unused")
public interface CartaoServicePort {

    /**
     * Cria um novo cartão de crédito.
     * @param cartao o cartão a ser criado
     * @return o cartão criado
     */
    CartaoCredito criarCartao(CartaoCredito cartao);

    /**
     * Registra uma compra no cartão.
     * @param idCartao o ID do cartão
     * @param compra a compra a ser registrada
     * @return o cartão atualizado
     */
    CartaoCredito registrarCompra(String idCartao, Compra compra);

    /**
     * Consulta o saldo da fatura atual.
     * @param idCartao o ID do cartão
     * @return o saldo da fatura
     */
    BigDecimal consultarSaldoFatura(String idCartao);

    /**
     * Consulta o limite disponível.
     * @param idCartao o ID do cartão
     * @return o limite disponível
     */
    BigDecimal consultarLimiteDisponivel(String idCartao);

    /**
     * Lista as compras do cartão.
     * @param idCartao o ID do cartão
     * @return lista de compras
     */
    List<Compra> listarCompras(String idCartao);

    /**
     * Realiza o pagamento da fatura.
     * @param idCartao o ID do cartão
     * @param valorPagamento o valor a ser pago
     */
    void pagarFatura(String idCartao, BigDecimal valorPagamento);
}
