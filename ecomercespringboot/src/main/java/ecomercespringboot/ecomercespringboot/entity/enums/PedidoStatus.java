package ecomercespringboot.ecomercespringboot.entity.enums;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Status possiveis do pedido")
public enum PedidoStatus {
    ABERTO,
    PAGO,
    ENVIADO,
    CANCELADO
}
