package ecomercespringboot.ecomercespringboot.entity.enums;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Formas de pagamento disponiveis")
public enum FormaPagamento {
    CARTAO,
    PIX,
    BOLETO
}
