package ecomercespringboot.ecomercespringboot.mapper;

import ecomercespringboot.ecomercespringboot.dto.request.ClienteRequestDTO;
import ecomercespringboot.ecomercespringboot.dto.response.ClienteResponseDTO;
import ecomercespringboot.ecomercespringboot.entity.Cliente;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ClienteMapper {

    Cliente toEntity(ClienteRequestDTO dto);

    ClienteResponseDTO toResponseDTO(Cliente cliente);

    void updateFromDto(ClienteRequestDTO dto, @MappingTarget Cliente cliente);
}
