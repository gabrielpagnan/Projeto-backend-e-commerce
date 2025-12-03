package ecomercespringboot.ecomercespringboot.mapper;

import ecomercespringboot.ecomercespringboot.dto.request.CategoriaRequestDTO;
import ecomercespringboot.ecomercespringboot.dto.response.CategoriaResponseDTO;
import ecomercespringboot.ecomercespringboot.entity.Categoria;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CategoriaMapper {

    Categoria toEntity(CategoriaRequestDTO dto);

    CategoriaResponseDTO toResponseDTO(Categoria categoria);

    void updateFromDto(CategoriaRequestDTO dto, @MappingTarget Categoria categoria);
}
