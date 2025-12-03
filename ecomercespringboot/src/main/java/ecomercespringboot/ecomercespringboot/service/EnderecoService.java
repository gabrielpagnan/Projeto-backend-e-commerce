package ecomercespringboot.ecomercespringboot.service;

import ecomercespringboot.ecomercespringboot.dto.request.EnderecoRequestDTO;
import ecomercespringboot.ecomercespringboot.dto.response.EnderecoResponseDTO;
import ecomercespringboot.ecomercespringboot.entity.Endereco;
import ecomercespringboot.ecomercespringboot.exception.ResourceNotFoundException;
import ecomercespringboot.ecomercespringboot.mapper.EnderecoMapper;
import ecomercespringboot.ecomercespringboot.repository.EnderecoRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class EnderecoService {

    private final EnderecoRepository enderecoRepository;
    private final EnderecoMapper enderecoMapper;
    private final ClienteService clienteService;

    @Transactional
    public EnderecoResponseDTO criar(EnderecoRequestDTO dto) {
        Endereco endereco = enderecoMapper.toEntity(dto);
        endereco.setCliente(clienteService.buscarEntidade(dto.getClienteId()));
        return enderecoMapper.toResponseDTO(enderecoRepository.save(endereco));
    }

    @Transactional(readOnly = true)
    public List<EnderecoResponseDTO> listarTodos() {
        return enderecoRepository.findAll().stream().map(enderecoMapper::toResponseDTO).toList();
    }

    @Transactional(readOnly = true)
    public EnderecoResponseDTO buscarPorId(Long id) {
        return enderecoMapper.toResponseDTO(buscarEntidade(id));
    }

    @Transactional
    public EnderecoResponseDTO atualizar(Long id, EnderecoRequestDTO dto) {
        Endereco endereco = buscarEntidade(id);
        enderecoMapper.updateFromDto(dto, endereco);
        endereco.setCliente(clienteService.buscarEntidade(dto.getClienteId()));
        return enderecoMapper.toResponseDTO(enderecoRepository.save(endereco));
    }

    @Transactional
    public void deletar(Long id) {
        Endereco endereco = buscarEntidade(id);
        enderecoRepository.delete(endereco);
    }

    private Endereco buscarEntidade(Long id) {
        return enderecoRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Endereço não encontrado"));
    }
}
