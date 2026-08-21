package com.proway.api_gerencia_cartoes.application;

import com.proway.api_gerencia_cartoes.domain.model.Compra;
import com.proway.api_gerencia_cartoes.domain.model.Fatura;
import com.proway.api_gerencia_cartoes.domain.ports.CartaoRepositoryPort;
import com.proway.api_gerencia_cartoes.domain.ports.CartaoServicePort;
import com.proway.api_gerencia_cartoes.domain.ports.FaturaRepositoryPort;
import com.proway.api_gerencia_cartoes.domain.model.CartaoCredito;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Optional;

/**
 * Serviço de aplicação para gerenciar operações com cartões de crédito.
 * Implementa a lógica de negócio relacionada a cartões.
 */
@Service
@RequiredArgsConstructor
@SuppressWarnings("unused")
public class CartaoService implements CartaoServicePort {

    private final CartaoRepositoryPort cartaoRepository;
    private final FaturaRepositoryPort faturaRepository;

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

        CartaoCredito salvo = cartaoRepository.salvar(cartao);
        atualizarFaturaDoMesCorrente(salvo);
        return salvo;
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
        atualizarFaturaDoMesCorrente(cartao);
    }

    /**
     * Cria ou atualiza a fatura do mês corrente para o cartão informado,
     * refletindo o saldo atual da fatura e o status de pagamento.
     * @param cartao o cartão de crédito com o saldo atualizado
     */
    private void atualizarFaturaDoMesCorrente(CartaoCredito cartao) {
        LocalDate mesReferencia = YearMonth.now().atDay(1);

        Optional<Fatura> faturaExistente = faturaRepository.buscarPorCartao(cartao.getId())
                .stream()
                .filter(f -> mesReferencia.equals(f.getMesReferencia()))
                .findFirst();

        Fatura fatura = faturaExistente.orElseGet(() -> Fatura.builder()
                .idCartao(cartao.getId())
                .mesReferencia(mesReferencia)
                .build());

        fatura.setValorTotal(cartao.getSaldoFaturaAtual());
        fatura.setPaga(cartao.getSaldoFaturaAtual().compareTo(BigDecimal.ZERO) == 0);

        faturaRepository.salvar(fatura);
    }
}

