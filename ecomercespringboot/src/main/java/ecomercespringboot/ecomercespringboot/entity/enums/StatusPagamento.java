package ecomercespringboot.ecomercespringboot.entity.enums;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Status possiveis de um pagamento")
public enum StatusPagamento {
    PENDENTE,
    PAGO,
    CANCELADO
}
