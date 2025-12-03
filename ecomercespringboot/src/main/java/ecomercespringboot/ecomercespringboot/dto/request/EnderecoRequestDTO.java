package ecomercespringboot.ecomercespringboot.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
@Schema(description = "Dados para criar ou atualizar um endereco de cliente")
public class EnderecoRequestDTO {

    @Schema(description = "Logradouro do endereco", example = "Rua das Flores")
    @NotBlank
    private String logradouro;

    @Schema(description = "Numero do endereco", example = "123")
    @NotBlank
    private String numero;

    @Schema(description = "Complemento opcional", example = "Apto 45")
    private String complemento;

    @Schema(description = "Bairro do endereco", example = "Centro")
    @NotBlank
    private String bairro;

    @Schema(description = "Cidade do endereco", example = "Sao Paulo")
    @NotBlank
    private String cidade;

    @Schema(description = "Estado em UF", example = "SP")
    @NotBlank
    private String estado;

    @Schema(description = "CEP no formato 00000-000", example = "01000-000")
    @NotBlank
    private String cep;

    @Schema(description = "Identificador do cliente dono do endereco", example = "1")
    @NotNull
    private Long clienteId;
}
