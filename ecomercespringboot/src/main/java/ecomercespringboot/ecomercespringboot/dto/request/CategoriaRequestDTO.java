package ecomercespringboot.ecomercespringboot.dto.request;

import jakarta.validation.constraints.NotBlank;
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
@Schema(description = "Dados para criar ou atualizar categoria")
public class CategoriaRequestDTO {

    @Schema(description = "Nome da categoria", example = "Eletronicos")
    @NotBlank
    private String nome;

    @Schema(description = "Descricao breve da categoria", example = "Itens de tecnologia e informatica")
    @NotBlank
    private String descricao;
}
