package ecomercespringboot.ecomercespringboot.dto.request;

import ecomercespringboot.ecomercespringboot.entity.enums.PedidoStatus;
import jakarta.validation.constraints.NotNull;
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
@Schema(description = "Dados para criar ou atualizar um pedido")
public class PedidoRequestDTO {

    @Schema(description = "Data e hora do pedido no formato ISO 8601", example = "2025-12-02T09:00:00")
    private LocalDateTime dataPedido;

    @Schema(description = "Status do pedido", example = "ABERTO")
    private PedidoStatus status;

    @Schema(description = "Identificador do cliente responsavel pelo pedido", example = "1")
    @NotNull
    private Long clienteId;
}
