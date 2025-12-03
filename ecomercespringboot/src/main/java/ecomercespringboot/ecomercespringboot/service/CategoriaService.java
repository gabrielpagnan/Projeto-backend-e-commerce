package ecomercespringboot.ecomercespringboot.service;

import ecomercespringboot.ecomercespringboot.dto.request.CategoriaRequestDTO;
import ecomercespringboot.ecomercespringboot.dto.response.CategoriaResponseDTO;
import ecomercespringboot.ecomercespringboot.entity.Categoria;
import ecomercespringboot.ecomercespringboot.exception.ResourceNotFoundException;
import ecomercespringboot.ecomercespringboot.mapper.CategoriaMapper;
import ecomercespringboot.ecomercespringboot.repository.CategoriaRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;
    private final CategoriaMapper categoriaMapper;

    @Transactional
    public CategoriaResponseDTO criar(CategoriaRequestDTO dto) {
        Categoria categoria = categoriaMapper.toEntity(dto);
        return categoriaMapper.toResponseDTO(categoriaRepository.save(categoria));
    }

    @Transactional(readOnly = true)
    public List<CategoriaResponseDTO> listarTodos() {
        return categoriaRepository.findAll().stream().map(categoriaMapper::toResponseDTO).toList();
    }

    @Transactional(readOnly = true)
    public CategoriaResponseDTO buscarPorId(Long id) {
        return categoriaMapper.toResponseDTO(buscarEntidade(id));
    }

    @Transactional
    public CategoriaResponseDTO atualizar(Long id, CategoriaRequestDTO dto) {
        Categoria categoria = buscarEntidade(id);
        categoriaMapper.updateFromDto(dto, categoria);
        return categoriaMapper.toResponseDTO(categoriaRepository.save(categoria));
    }

    @Transactional
    public void deletar(Long id) {
        Categoria categoria = buscarEntidade(id);
        categoriaRepository.delete(categoria);
    }

    private Categoria buscarEntidade(Long id) {
        return categoriaRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria não encontrada"));
    }
}
