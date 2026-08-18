package com.proway.api_gerencia_cartoes.interfaceadapters.web.mapper;

import com.proway.api_gerencia_cartoes.domain.model.CartaoCredito;
import com.proway.api_gerencia_cartoes.domain.model.Compra;
import com.proway.api_gerencia_cartoes.interfaceadapters.web.dto.CartaoCreditoDTO;
import com.proway.api_gerencia_cartoes.interfaceadapters.web.dto.CompraDTO;
import com.proway.api_gerencia_cartoes.interfaceadapters.web.dto.CriarCartaoRequestDTO;
import com.proway.api_gerencia_cartoes.interfaceadapters.web.dto.RegistrarCompraRequestDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Mapper para conversão entre DTOs e Entidades de Domínio.
 * Utiliza MapStruct para gerar implementações automáticas.
 */
@Mapper(componentModel = "spring")
@SuppressWarnings("unused")
public interface CartaoDTOMapper {

    CartaoDTOMapper INSTANCE = Mappers.getMapper(CartaoDTOMapper.class);

    CartaoCreditoDTO toDTO(CartaoCredito cartao);

    List<CartaoCreditoDTO> toDTOList(List<CartaoCredito> cartoes);

    CompraDTO toDTO(Compra compra);

    List<CompraDTO> toCompraDTOList(List<Compra> compras);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "limiteDisponivel", ignore = true)
    @Mapping(target = "saldoFaturaAtual", ignore = true)
    @Mapping(target = "compras", expression = "java(java.util.List.of())")
    CartaoCredito toDomain(CriarCartaoRequestDTO dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "dataHora", ignore = true)
    Compra toDomain(RegistrarCompraRequestDTO dto);
    
    /**
     * Método auxiliar para aplicar data/hora após mapeamento.
     */
    default Compra toDomainWithDateTime(RegistrarCompraRequestDTO dto) {
        Compra compra = toDomain(dto);
        compra.setDataHora(LocalDateTime.now());
        return compra;
    }
}