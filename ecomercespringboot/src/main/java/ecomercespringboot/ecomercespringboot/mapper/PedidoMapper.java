package ecomercespringboot.ecomercespringboot.mapper;

import ecomercespringboot.ecomercespringboot.dto.request.PedidoRequestDTO;
import ecomercespringboot.ecomercespringboot.dto.response.PedidoResponseDTO;
import ecomercespringboot.ecomercespringboot.entity.Pedido;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface PedidoMapper {

    @Mapping(target = "cliente", ignore = true)
    @Mapping(target = "pagamento", ignore = true)
    @Mapping(target = "valorTotal", ignore = true)
    Pedido toEntity(PedidoRequestDTO dto);

    @Mapping(target = "clienteId", source = "cliente.id")
    @Mapping(target = "clienteNome", source = "cliente.nome")
    PedidoResponseDTO toResponseDTO(Pedido pedido);

    @Mapping(target = "cliente", ignore = true)
    @Mapping(target = "pagamento", ignore = true)
    @Mapping(target = "valorTotal", ignore = true)
    void updateFromDto(PedidoRequestDTO dto, @MappingTarget Pedido pedido);
}
