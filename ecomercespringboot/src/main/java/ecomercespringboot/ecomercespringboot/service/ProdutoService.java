package ecomercespringboot.ecomercespringboot.service;

import ecomercespringboot.ecomercespringboot.dto.request.ProdutoRequestDTO;
import ecomercespringboot.ecomercespringboot.dto.response.ProdutoResponseDTO;
import ecomercespringboot.ecomercespringboot.entity.Categoria;
import ecomercespringboot.ecomercespringboot.entity.Produto;
import ecomercespringboot.ecomercespringboot.exception.ResourceNotFoundException;
import ecomercespringboot.ecomercespringboot.mapper.ProdutoMapper;
import ecomercespringboot.ecomercespringboot.repository.CategoriaRepository;
import ecomercespringboot.ecomercespringboot.repository.ProdutoRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ProdutoService {

    private final ProdutoRepository produtoRepository;
    private final CategoriaRepository categoriaRepository;
    private final ProdutoMapper produtoMapper;

    @Transactional
    public ProdutoResponseDTO criar(ProdutoRequestDTO dto) {
        Produto produto = produtoMapper.toEntity(dto);
        produto.setCategoria(buscarCategoria(dto.getCategoriaId()));
        return produtoMapper.toResponseDTO(produtoRepository.save(produto));
    }

    @Transactional(readOnly = true)
    public List<ProdutoResponseDTO> listarTodos() {
        return produtoRepository.findAll().stream().map(produtoMapper::toResponseDTO).toList();
    }

    @Transactional(readOnly = true)
    public ProdutoResponseDTO buscarPorId(Long id) {
        return produtoMapper.toResponseDTO(buscarEntidade(id));
    }

    @Transactional
    public ProdutoResponseDTO atualizar(Long id, ProdutoRequestDTO dto) {
        Produto produto = buscarEntidade(id);
        produtoMapper.updateFromDto(dto, produto);
        produto.setCategoria(buscarCategoria(dto.getCategoriaId()));
        return produtoMapper.toResponseDTO(produtoRepository.save(produto));
    }

    @Transactional
    public void deletar(Long id) {
        Produto produto = buscarEntidade(id);
        produtoRepository.delete(produto);
    }

    private Produto buscarEntidade(Long id) {
        return produtoRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado"));
    }

    private Categoria buscarCategoria(Long categoriaId) {
        return categoriaRepository
                .findById(categoriaId)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria não encontrada"));
    }
}
