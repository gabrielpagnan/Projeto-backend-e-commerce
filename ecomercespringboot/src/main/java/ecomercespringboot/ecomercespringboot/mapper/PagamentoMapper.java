package ecomercespringboot.ecomercespringboot.mapper;

import ecomercespringboot.ecomercespringboot.dto.request.PagamentoRequestDTO;
import ecomercespringboot.ecomercespringboot.dto.response.PagamentoResponseDTO;
import ecomercespringboot.ecomercespringboot.entity.Pagamento;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface PagamentoMapper {

    @Mapping(target = "pedido", ignore = true)
    Pagamento toEntity(PagamentoRequestDTO dto);

    @Mapping(target = "pedidoId", source = "pedido.id")
    PagamentoResponseDTO toResponseDTO(Pagamento pagamento);

    @Mapping(target = "pedido", ignore = true)
    void updateFromDto(PagamentoRequestDTO dto, @MappingTarget Pagamento pagamento);
}
