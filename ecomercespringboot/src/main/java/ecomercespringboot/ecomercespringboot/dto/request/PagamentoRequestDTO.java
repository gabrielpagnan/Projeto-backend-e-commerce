package ecomercespringboot.ecomercespringboot.dto.request;

import ecomercespringboot.ecomercespringboot.entity.enums.FormaPagamento;
import ecomercespringboot.ecomercespringboot.entity.enums.StatusPagamento;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import io.swagger.v3.oas.annotations.media.Schema;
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
@Schema(description = "Dados para registrar ou atualizar um pagamento de pedido")
public class PagamentoRequestDTO {

    @Schema(description = "Data e hora do pagamento no formato ISO 8601", example = "2025-12-03T10:15:30")
    private LocalDateTime dataPagamento;

    @Schema(description = "Valor pago pelo cliente", example = "399.80")
    @NotNull
    @Positive
    private BigDecimal valorPago;

    @Schema(description = "Forma de pagamento utilizada", example = "CARTAO")
    @NotNull
    private FormaPagamento formaPagamento;

    @Schema(description = "Status atual do pagamento", example = "PAGO")
    @NotNull
    private StatusPagamento statusPagamento;

    @Schema(description = "Identificador do pedido vinculado ao pagamento", example = "1")
    @NotNull
    private Long pedidoId;
}
