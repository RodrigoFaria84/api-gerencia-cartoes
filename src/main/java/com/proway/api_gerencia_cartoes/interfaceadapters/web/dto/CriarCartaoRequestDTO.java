package com.proway.api_gerencia_cartoes.interfaceadapters.web.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * DTO para requisição de criação de novo cartão.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@SuppressWarnings("unused")
public class CriarCartaoRequestDTO {

    @NotBlank(message = "Nome do titular é obrigatório")
    @Size(min = 3, max = 100, message = "Nome do titular deve ter entre 3 e 100 caracteres")
    private String nomeTitular;

    @NotBlank(message = "Número mascarado é obrigatório")
    @Size(min = 4, max = 20, message = "Número mascarado deve ter entre 4 e 20 caracteres")
    private String numeroMascarado;

    @NotNull(message = "Limite total é obrigatório")
    @DecimalMin(value = "0.01", message = "Limite total deve ser maior que zero")
    private BigDecimal limiteTotal;
}