package com.proway.api_gerencia_cartoes.controllers;

import com.proway.api_gerencia_cartoes.domain.model.CartaoCredito;
import com.proway.api_gerencia_cartoes.domain.model.Compra;
import com.proway.api_gerencia_cartoes.domain.ports.CartaoServicePort;
import com.proway.api_gerencia_cartoes.interfaceadapters.web.dto.*;
import com.proway.api_gerencia_cartoes.interfaceadapters.web.mapper.CartaoDTOMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/cartoes")
@RequiredArgsConstructor
@Tag(name = "Cartões de Crédito", description = "API de gerenciamento de cartões de crédito")
@SuppressWarnings("unused")
public class CartaoController {

    private final CartaoServicePort cartaoService;
    private final CartaoDTOMapper mapper;

    @PostMapping
    @Operation(
            summary = "Criar novo cartão",
            description = "Cria um novo cartão de crédito com limite total informado.",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = CriarCartaoRequestDTO.class),
                            examples = @ExampleObject(
                                    value = """
                                            {
                                              "nomeTitular": "Rodrigo Silva",
                                              "numeroMascarado": "**** **** **** 1234",
                                              "limiteTotal": 5000.00
                                            }
                                            """
                            )
                    )
            ),
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Cartão criado com sucesso",
                            content = @Content(schema = @Schema(implementation = CartaoCreditoDTO.class))
                    ),
                    @ApiResponse(responseCode = "400", description = "Dados inválidos")
            }
    )
    public ResponseEntity<CartaoCreditoDTO> criar(@Valid @RequestBody CriarCartaoRequestDTO dto) {
        CartaoCredito cartao = cartaoService.criarCartao(mapper.toDomain(dto));
        return ResponseEntity.ok(mapper.toDTO(cartao));
    }

    @PostMapping("/{id}/compras")
    @Operation(
            summary = "Registrar compra",
            description = "Registra uma nova compra no cartão informado.",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Compra registrada",
                            content = @Content(schema = @Schema(implementation = CartaoCreditoDTO.class))
                    ),
                    @ApiResponse(responseCode = "404", description = "Cartão não encontrado")
            }
    )
    public ResponseEntity<CartaoCreditoDTO> registrarCompra(
            @PathVariable String id,
            @Valid @RequestBody RegistrarCompraRequestDTO dto) {

        Compra compra = mapper.toDomainWithDateTime(dto);
        CartaoCredito cartao = cartaoService.registrarCompra(id, compra);
        return ResponseEntity.ok(mapper.toDTO(cartao));
    }

    @GetMapping("/{id}/saldo-fatura")
    @Operation(
            summary = "Consultar saldo da fatura",
            description = "Retorna o valor atual da fatura do cartão.",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Saldo retornado",
                            content = @Content(schema = @Schema(implementation = BigDecimal.class))
                    ),
                    @ApiResponse(responseCode = "404", description = "Cartão não encontrado")
            }
    )
    public ResponseEntity<BigDecimal> saldoFatura(
            @PathVariable String id) {
        return ResponseEntity.ok(cartaoService.consultarSaldoFatura(id));
    }

    @PostMapping("/{id}/pagamento")
    @Operation(
            summary = "Pagar fatura",
            description = "Realiza o pagamento da fatura do cartão.",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = PagarFaturaRequestDTO.class),
                            examples = @ExampleObject(
                                    value = """
                                            {
                                              "valorPagamento": 300.00
                                            }
                                            """
                            )
                    )
            )
    )
    public ResponseEntity<Void> pagarFatura(
            @PathVariable String id,
            @Valid @RequestBody PagarFaturaRequestDTO dto) {

        cartaoService.pagarFatura(id, dto.getValorPagamento());
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/compras")
    @Operation(
            summary = "Listar compras",
            description = "Lista todas as compras associadas ao cartão.",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Lista de compras",
                            content = @Content(schema = @Schema(implementation = CompraDTO.class))
                    )
            }
    )
    public ResponseEntity<List<CompraDTO>> listarCompras(
            @PathVariable String id) {

        List<Compra> compras = cartaoService.listarCompras(id);
        return ResponseEntity.ok(mapper.toCompraDTOList(compras));
    }
}
