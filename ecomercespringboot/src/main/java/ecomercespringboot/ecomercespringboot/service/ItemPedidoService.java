package ecomercespringboot.ecomercespringboot.service;

import ecomercespringboot.ecomercespringboot.dto.request.ItemPedidoRequestDTO;
import ecomercespringboot.ecomercespringboot.dto.response.ItemPedidoResponseDTO;
import ecomercespringboot.ecomercespringboot.entity.ItemPedido;
import ecomercespringboot.ecomercespringboot.entity.Pedido;
import ecomercespringboot.ecomercespringboot.entity.Produto;
import ecomercespringboot.ecomercespringboot.exception.ResourceNotFoundException;
import ecomercespringboot.ecomercespringboot.mapper.ItemPedidoMapper;
import ecomercespringboot.ecomercespringboot.repository.ItemPedidoRepository;
import ecomercespringboot.ecomercespringboot.repository.ProdutoRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ItemPedidoService {

    private final ItemPedidoRepository itemPedidoRepository;
    private final ProdutoRepository produtoRepository;
    private final PedidoService pedidoService;
    private final ItemPedidoMapper itemPedidoMapper;

    @Transactional
    public ItemPedidoResponseDTO criar(ItemPedidoRequestDTO dto) {
        ItemPedido itemPedido = itemPedidoMapper.toEntity(dto);
        Produto produto = buscarProduto(dto.getProdutoId());
        Pedido pedido = pedidoService.buscarEntidade(dto.getPedidoId());
        itemPedido.setProduto(produto);
        itemPedido.setPedido(pedido);
        itemPedido.setPrecoUnitario(produto.getPreco());
        ItemPedido salvo = itemPedidoRepository.save(itemPedido);
        pedidoService.recalcularValorTotal(pedido.getId());
        return itemPedidoMapper.toResponseDTO(salvo);
    }

    @Transactional(readOnly = true)
    public List<ItemPedidoResponseDTO> listarTodos() {
        return itemPedidoRepository.findAll().stream().map(itemPedidoMapper::toResponseDTO).toList();
    }

    @Transactional(readOnly = true)
    public ItemPedidoResponseDTO buscarPorId(Long id) {
        return itemPedidoMapper.toResponseDTO(buscarEntidade(id));
    }

    @Transactional
    public ItemPedidoResponseDTO atualizar(Long id, ItemPedidoRequestDTO dto) {
        ItemPedido itemPedido = buscarEntidade(id);
        itemPedidoMapper.updateFromDto(dto, itemPedido);
        itemPedido.setProduto(buscarProduto(dto.getProdutoId()));
        itemPedido.setPedido(pedidoService.buscarEntidade(dto.getPedidoId()));
        itemPedido.setPrecoUnitario(itemPedido.getProduto().getPreco());
        ItemPedido atualizado = itemPedidoRepository.save(itemPedido);
        pedidoService.recalcularValorTotal(atualizado.getPedido().getId());
        return itemPedidoMapper.toResponseDTO(atualizado);
    }

    @Transactional
    public void deletar(Long id) {
        ItemPedido itemPedido = buscarEntidade(id);
        Long pedidoId = itemPedido.getPedido().getId();
        itemPedidoRepository.delete(itemPedido);
        pedidoService.recalcularValorTotal(pedidoId);
    }

    private ItemPedido buscarEntidade(Long id) {
        return itemPedidoRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item do pedido não encontrado"));
    }

    private Produto buscarProduto(Long id) {
        return produtoRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado"));
    }
}
