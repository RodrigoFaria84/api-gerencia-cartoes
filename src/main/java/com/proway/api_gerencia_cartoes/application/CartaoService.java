package com.proway.api_gerencia_cartoes.application;

import com.proway.api_gerencia_cartoes.domain.model.Compra;
import com.proway.api_gerencia_cartoes.domain.ports.CartaoRepositoryPort;
import com.proway.api_gerencia_cartoes.domain.ports.CartaoServicePort;
import com.proway.api_gerencia_cartoes.domain.model.CartaoCredito;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

/**
 * Serviço de aplicação para gerenciar operações com cartões de crédito.
 * Implementa a lógica de negócio relacionada a cartões.
 */
@Service
@RequiredArgsConstructor
@SuppressWarnings("unused")
public class CartaoService implements CartaoServicePort {

    private final CartaoRepositoryPort cartaoRepository;

    @Override
    public CartaoCredito criarCartao(CartaoCredito cartao) {
        cartao.setLimiteDisponivel(cartao.getLimiteTotal());
        cartao.setSaldoFaturaAtual(BigDecimal.ZERO);
        return cartaoRepository.salvar(cartao);
    }

    @Override
    public CartaoCredito registrarCompra(String idCartao, Compra compra) {
        CartaoCredito cartao = cartaoRepository.buscarPorId(idCartao)
                .orElseThrow(() -> new RuntimeException("Cartão não encontrado"));

        BigDecimal novoSaldo = cartao.getSaldoFaturaAtual().add(compra.getValor());
        BigDecimal novoLimiteDisp = cartao.getLimiteDisponivel().subtract(compra.getValor());

        cartao.setSaldoFaturaAtual(novoSaldo);
        cartao.setLimiteDisponivel(novoLimiteDisp);
        cartao.getCompras().add(compra);

        return cartaoRepository.salvar(cartao);
    }

    @Override
    public BigDecimal consultarSaldoFatura(String idCartao) {
        return cartaoRepository.buscarPorId(idCartao)
                .map(CartaoCredito::getSaldoFaturaAtual)
                .orElseThrow(() -> new RuntimeException("Cartão não encontrado"));
    }

    @Override
    public BigDecimal consultarLimiteDisponivel(String idCartao) {
        return cartaoRepository.buscarPorId(idCartao)
                .map(CartaoCredito::getLimiteDisponivel)
                .orElseThrow(() -> new RuntimeException("Cartão não encontrado"));
    }

    @Override
    public List<Compra> listarCompras(String idCartao) {
        return cartaoRepository.buscarPorId(idCartao)
                .map(CartaoCredito::getCompras)
                .orElseThrow(() -> new RuntimeException("Cartão não encontrado"));
    }

    @Override
    public void pagarFatura(String idCartao, BigDecimal valorPagamento) {
        CartaoCredito cartao = cartaoRepository.buscarPorId(idCartao)
                .orElseThrow(() -> new RuntimeException("Cartão não encontrado"));

        BigDecimal novoSaldo = cartao.getSaldoFaturaAtual().subtract(valorPagamento);
        BigDecimal novoLimiteDisp = cartao.getLimiteDisponivel().add(valorPagamento);

        cartao.setSaldoFaturaAtual(novoSaldo.max(BigDecimal.ZERO));
        cartao.setLimiteDisponivel(novoLimiteDisp);
        cartaoRepository.salvar(cartao);
    }
}
