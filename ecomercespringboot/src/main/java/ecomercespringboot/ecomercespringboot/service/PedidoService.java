package ecomercespringboot.ecomercespringboot.service;

import ecomercespringboot.ecomercespringboot.dto.request.PedidoRequestDTO;
import ecomercespringboot.ecomercespringboot.dto.response.PedidoResponseDTO;
import ecomercespringboot.ecomercespringboot.entity.Pedido;
import ecomercespringboot.ecomercespringboot.entity.enums.PedidoStatus;
import ecomercespringboot.ecomercespringboot.exception.BusinessException;
import ecomercespringboot.ecomercespringboot.exception.ResourceNotFoundException;
import ecomercespringboot.ecomercespringboot.mapper.PedidoMapper;
import ecomercespringboot.ecomercespringboot.repository.ItemPedidoRepository;
import ecomercespringboot.ecomercespringboot.repository.PedidoRepository;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final PedidoMapper pedidoMapper;
    private final ClienteService clienteService;
    private final ItemPedidoRepository itemPedidoRepository;

    @Transactional
    public PedidoResponseDTO criar(PedidoRequestDTO dto) {
        Pedido pedido = pedidoMapper.toEntity(dto);
        pedido.setCliente(clienteService.buscarEntidade(dto.getClienteId()));
        pedido.setDataPedido(dto.getDataPedido() != null ? dto.getDataPedido() : LocalDateTime.now());
        pedido.setStatus(dto.getStatus() != null ? dto.getStatus() : PedidoStatus.ABERTO);
        pedido.setValorTotal(BigDecimal.ZERO);
        Pedido salvo = pedidoRepository.save(pedido);
        recalcularValorTotal(salvo.getId());
        return pedidoMapper.toResponseDTO(buscarEntidade(salvo.getId()));
    }

    @Transactional(readOnly = true)
    public List<PedidoResponseDTO> listarTodos() {
        return pedidoRepository.findAll().stream().map(pedidoMapper::toResponseDTO).toList();
    }

    @Transactional(readOnly = true)
    public PedidoResponseDTO buscarPorId(Long id) {
        return pedidoMapper.toResponseDTO(buscarEntidade(id));
    }

    @Transactional
    public PedidoResponseDTO atualizar(Long id, PedidoRequestDTO dto) {
        Pedido pedido = buscarEntidade(id);
        if (dto.getClienteId() != null) {
            pedido.setCliente(clienteService.buscarEntidade(dto.getClienteId()));
        }
        if (dto.getDataPedido() != null) {
            pedido.setDataPedido(dto.getDataPedido());
        }
        if (dto.getStatus() != null) {
            pedido.setStatus(dto.getStatus());
        }
        Pedido atualizado = pedidoRepository.save(pedido);
        recalcularValorTotal(atualizado.getId());
        return pedidoMapper.toResponseDTO(atualizado);
    }

    @Transactional
    public void deletar(Long id) {
        Pedido pedido = buscarEntidade(id);
        if (!itemPedidoRepository.findByPedidoId(id).isEmpty()) {
            throw new BusinessException("Pedido possui itens e não pode ser removido");
        }
        if (pedido.getPagamento() != null) {
            throw new BusinessException("Pedido possui pagamento associado");
        }
        pedidoRepository.delete(pedido);
    }

    @Transactional
    public void recalcularValorTotal(Long pedidoId) {
        Pedido pedido = buscarEntidade(pedidoId);
        BigDecimal total = itemPedidoRepository.findByPedidoId(pedidoId).stream()
                .map(item -> item.getPrecoUnitario().multiply(BigDecimal.valueOf(item.getQuantidade())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        pedido.setValorTotal(total);
        pedidoRepository.save(pedido);
    }

    public Pedido buscarEntidade(Long id) {
        return pedidoRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido não encontrado"));
    }
}
