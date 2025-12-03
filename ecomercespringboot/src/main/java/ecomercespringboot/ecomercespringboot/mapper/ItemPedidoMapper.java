package ecomercespringboot.ecomercespringboot.mapper;

import ecomercespringboot.ecomercespringboot.dto.request.ItemPedidoRequestDTO;
import ecomercespringboot.ecomercespringboot.dto.response.ItemPedidoResponseDTO;
import ecomercespringboot.ecomercespringboot.entity.ItemPedido;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ItemPedidoMapper {

    @Mapping(target = "produto", ignore = true)
    @Mapping(target = "pedido", ignore = true)
    ItemPedido toEntity(ItemPedidoRequestDTO dto);

    @Mapping(target = "produtoId", source = "produto.id")
    @Mapping(target = "pedidoId", source = "pedido.id")
    ItemPedidoResponseDTO toResponseDTO(ItemPedido itemPedido);

    @Mapping(target = "produto", ignore = true)
    @Mapping(target = "pedido", ignore = true)
    void updateFromDto(ItemPedidoRequestDTO dto, @MappingTarget ItemPedido itemPedido);
}
