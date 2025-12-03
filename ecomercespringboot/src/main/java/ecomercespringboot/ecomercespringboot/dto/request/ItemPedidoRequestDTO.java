package ecomercespringboot.ecomercespringboot.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import java.math.BigDecimal;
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
@Schema(description = "Dados para criar ou atualizar um item de pedido")
public class ItemPedidoRequestDTO {

    @Schema(description = "Quantidade do produto no pedido", example = "2")
    @NotNull
    @Positive
    private Integer quantidade;

    @Schema(description = "Preco unitario aplicado ao item", example = "199.90")
    @NotNull
    @PositiveOrZero
    private BigDecimal precoUnitario;

    @Schema(description = "Identificador do produto", example = "1")
    @NotNull
    private Long produtoId;

    @Schema(description = "Identificador do pedido", example = "1")
    @NotNull
    private Long pedidoId;
}
