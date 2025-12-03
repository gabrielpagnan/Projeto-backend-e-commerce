package ecomercespringboot.ecomercespringboot.dto.request;

import jakarta.validation.constraints.Email;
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
@Schema(description = "Dados para criar ou atualizar um cliente")
public class ClienteRequestDTO {

    @Schema(description = "Nome completo do cliente", example = "Joao Silva")
    @NotBlank
    private String nome;

    @Schema(description = "Email do cliente", example = "joao@email.com")
    @Email
    @NotBlank
    private String email;

    @Schema(description = "Telefone com DDD", example = "11999999999")
    @NotBlank
    private String telefone;

    @Schema(description = "CPF do cliente apenas com numeros", example = "12345678900")
    @NotBlank
    private String cpf;
}
