package ecomercespringboot.ecomercespringboot.dto.request;

import jakarta.validation.constraints.NotBlank;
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
@Schema(description = "Dados para criar ou atualizar um produto")
public class ProdutoRequestDTO {

    @Schema(description = "Nome do produto", example = "Notebook")
    @NotBlank
    private String nome;

    @Schema(description = "Descricao do produto", example = "Notebook 16GB RAM")
    @NotBlank
    private String descricao;

    @Schema(description = "Preco unitario do produto", example = "4500.00")
    @NotNull
    @Positive
    private BigDecimal preco;

    @Schema(description = "Quantidade disponivel em estoque", example = "10")
    @NotNull
    @PositiveOrZero
    private Integer estoque;

    @Schema(description = "Identificador da categoria do produto", example = "1")
    @NotNull
    private Long categoriaId;
}
