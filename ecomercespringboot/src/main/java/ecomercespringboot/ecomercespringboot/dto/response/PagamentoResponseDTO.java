package ecomercespringboot.ecomercespringboot.dto.response;

import ecomercespringboot.ecomercespringboot.entity.enums.FormaPagamento;
import ecomercespringboot.ecomercespringboot.entity.enums.StatusPagamento;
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
public class PagamentoResponseDTO {

    private Long id;
    private LocalDateTime dataPagamento;
    private BigDecimal valorPago;
    private FormaPagamento formaPagamento;
    private StatusPagamento statusPagamento;
    private Long pedidoId;
}
