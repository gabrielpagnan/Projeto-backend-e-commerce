package ecomercespringboot.ecomercespringboot.service;

import ecomercespringboot.ecomercespringboot.dto.request.PagamentoRequestDTO;
import ecomercespringboot.ecomercespringboot.dto.response.PagamentoResponseDTO;
import ecomercespringboot.ecomercespringboot.entity.Pagamento;
import ecomercespringboot.ecomercespringboot.entity.Pedido;
import ecomercespringboot.ecomercespringboot.exception.BusinessException;
import ecomercespringboot.ecomercespringboot.exception.ResourceNotFoundException;
import ecomercespringboot.ecomercespringboot.mapper.PagamentoMapper;
import ecomercespringboot.ecomercespringboot.repository.PagamentoRepository;
import java.time.LocalDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PagamentoService {

    private final PagamentoRepository pagamentoRepository;
    private final PagamentoMapper pagamentoMapper;
    private final PedidoService pedidoService;

    @Transactional
    public PagamentoResponseDTO criar(PagamentoRequestDTO dto) {
        Pagamento pagamento = pagamentoMapper.toEntity(dto);
        Pedido pedido = pedidoService.buscarEntidade(dto.getPedidoId());
        if (pedido.getPagamento() != null) {
            throw new BusinessException("Pedido já possui pagamento registrado");
        }
        pagamento.setPedido(pedido);
        pagamento.setDataPagamento(dto.getDataPagamento() != null ? dto.getDataPagamento() : LocalDateTime.now());
        Pagamento salvo = pagamentoRepository.save(pagamento);
        return pagamentoMapper.toResponseDTO(salvo);
    }

    @Transactional(readOnly = true)
    public List<PagamentoResponseDTO> listarTodos() {
        return pagamentoRepository.findAll().stream().map(pagamentoMapper::toResponseDTO).toList();
    }

    @Transactional(readOnly = true)
    public PagamentoResponseDTO buscarPorId(Long id) {
        return pagamentoMapper.toResponseDTO(buscarEntidade(id));
    }

    @Transactional
    public PagamentoResponseDTO atualizar(Long id, PagamentoRequestDTO dto) {
        Pagamento pagamento = buscarEntidade(id);
        LocalDateTime dataPagamentoAtual = pagamento.getDataPagamento();
        pagamentoMapper.updateFromDto(dto, pagamento);
        pagamento.setPedido(validarPedidoDestino(dto.getPedidoId(), id));
        if (pagamento.getDataPagamento() == null) {
            pagamento.setDataPagamento(dataPagamentoAtual != null ? dataPagamentoAtual : LocalDateTime.now());
        }
        Pagamento atualizado = pagamentoRepository.save(pagamento);
        return pagamentoMapper.toResponseDTO(atualizado);
    }

    @Transactional
    public void deletar(Long id) {
        Pagamento pagamento = buscarEntidade(id);
        pagamentoRepository.delete(pagamento);
    }

    private Pagamento buscarEntidade(Long id) {
        return pagamentoRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pagamento não encontrado"));
    }

    private Pedido validarPedidoDestino(Long pedidoId, Long pagamentoId) {
        Pedido pedido = pedidoService.buscarEntidade(pedidoId);
        if (pedido.getPagamento() != null && !pedido.getPagamento().getId().equals(pagamentoId)) {
            throw new BusinessException("Pedido já possui outro pagamento");
        }
        return pedido;
    }
}
