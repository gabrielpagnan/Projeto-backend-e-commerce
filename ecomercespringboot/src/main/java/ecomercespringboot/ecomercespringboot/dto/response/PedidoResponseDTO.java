package ecomercespringboot.ecomercespringboot.dto.response;

import ecomercespringboot.ecomercespringboot.entity.enums.PedidoStatus;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PedidoResponseDTO {

    private Long id;
    private LocalDateTime dataPedido;
    private PedidoStatus status;
    private BigDecimal valorTotal;
    private Long clienteId;
    private String clienteNome;
}
