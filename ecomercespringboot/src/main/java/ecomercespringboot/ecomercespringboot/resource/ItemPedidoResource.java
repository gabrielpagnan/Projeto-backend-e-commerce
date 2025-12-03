package ecomercespringboot.ecomercespringboot.resource;

import ecomercespringboot.ecomercespringboot.dto.request.ItemPedidoRequestDTO;
import ecomercespringboot.ecomercespringboot.dto.response.ItemPedidoResponseDTO;
import ecomercespringboot.ecomercespringboot.service.ItemPedidoService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/itens-pedido")
@RequiredArgsConstructor
@Tag(name = "Itens de Pedido", description = "Operacoes de CRUD dos itens de um pedido")
public class ItemPedidoResource {

    private final ItemPedidoService itemPedidoService;

    @Operation(summary = "Cria item de pedido", description = "Adiciona um novo item vinculado a um pedido")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Item criado"),
        @ApiResponse(responseCode = "400", description = "Dados invalidos"),
        @ApiResponse(responseCode = "404", description = "Pedido ou produto nao encontrado")
    })
    @PostMapping
    public ResponseEntity<ItemPedidoResponseDTO> criar(@Valid @RequestBody ItemPedidoRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(itemPedidoService.criar(dto));
    }

    @Operation(summary = "Lista itens de pedido", description = "Retorna todos os itens cadastrados")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
    })
    @GetMapping
    public ResponseEntity<List<ItemPedidoResponseDTO>> listarTodos() {
        return ResponseEntity.ok(itemPedidoService.listarTodos());
    }

    @Operation(summary = "Busca item por id", description = "Retorna um item de pedido pelo identificador")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Item encontrado"),
        @ApiResponse(responseCode = "404", description = "Item nao encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ItemPedidoResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(itemPedidoService.buscarPorId(id));
    }

    @Operation(summary = "Atualiza item de pedido", description = "Atualiza quantidade ou preco de um item")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Item atualizado"),
        @ApiResponse(responseCode = "400", description = "Dados invalidos"),
        @ApiResponse(responseCode = "404", description = "Item nao encontrado")
    })
    @PutMapping("/{id}")
    public ResponseEntity<ItemPedidoResponseDTO> atualizar(
            @PathVariable Long id, @Valid @RequestBody ItemPedidoRequestDTO dto) {
        return ResponseEntity.ok(itemPedidoService.atualizar(id, dto));
    }

    @Operation(summary = "Remove item de pedido", description = "Remove um item de pedido existente")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Item removido"),
        @ApiResponse(responseCode = "404", description = "Item nao encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        itemPedidoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
