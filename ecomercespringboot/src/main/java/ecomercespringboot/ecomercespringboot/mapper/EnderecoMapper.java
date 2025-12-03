package ecomercespringboot.ecomercespringboot.mapper;

import ecomercespringboot.ecomercespringboot.dto.request.EnderecoRequestDTO;
import ecomercespringboot.ecomercespringboot.dto.response.EnderecoResponseDTO;
import ecomercespringboot.ecomercespringboot.entity.Endereco;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface EnderecoMapper {

    @Mapping(target = "cliente", ignore = true)
    Endereco toEntity(EnderecoRequestDTO dto);

    @Mapping(target = "clienteId", source = "cliente.id")
    EnderecoResponseDTO toResponseDTO(Endereco endereco);

    @Mapping(target = "cliente", ignore = true)
    void updateFromDto(EnderecoRequestDTO dto, @MappingTarget Endereco endereco);
}
