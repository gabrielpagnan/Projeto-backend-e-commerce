package ecomercespringboot.ecomercespringboot.mapper;

import ecomercespringboot.ecomercespringboot.dto.request.ProdutoRequestDTO;
import ecomercespringboot.ecomercespringboot.dto.response.ProdutoResponseDTO;
import ecomercespringboot.ecomercespringboot.entity.Produto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ProdutoMapper {

    @Mapping(target = "categoria", ignore = true)
    Produto toEntity(ProdutoRequestDTO dto);

    @Mapping(target = "categoriaId", source = "categoria.id")
    @Mapping(target = "categoriaNome", source = "categoria.nome")
    ProdutoResponseDTO toResponseDTO(Produto produto);

    @Mapping(target = "categoria", ignore = true)
    void updateFromDto(ProdutoRequestDTO dto, @MappingTarget Produto produto);
}
