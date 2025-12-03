package ecomercespringboot.ecomercespringboot.resource;

import ecomercespringboot.ecomercespringboot.dto.request.PagamentoRequestDTO;
import ecomercespringboot.ecomercespringboot.dto.response.PagamentoResponseDTO;
import ecomercespringboot.ecomercespringboot.service.PagamentoService;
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
@RequestMapping("/api/pagamentos")
@RequiredArgsConstructor
@Tag(name = "Pagamentos", description = "Operacoes de CRUD de pagamentos dos pedidos")
public class PagamentoResource {

    private final PagamentoService pagamentoService;

    @Operation(summary = "Registra pagamento", description = "Cria um pagamento para um pedido")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Pagamento criado"),
        @ApiResponse(responseCode = "400", description = "Dados invalidos"),
        @ApiResponse(responseCode = "404", description = "Pedido nao encontrado")
    })
    @PostMapping
    public ResponseEntity<PagamentoResponseDTO> criar(@Valid @RequestBody PagamentoRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pagamentoService.criar(dto));
    }

    @Operation(summary = "Lista pagamentos", description = "Retorna todos os pagamentos cadastrados")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
    })
    @GetMapping
    public ResponseEntity<List<PagamentoResponseDTO>> listarTodos() {
        return ResponseEntity.ok(pagamentoService.listarTodos());
    }

    @Operation(summary = "Busca pagamento por id", description = "Retorna um pagamento pelo identificador")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Pagamento encontrado"),
        @ApiResponse(responseCode = "404", description = "Pagamento nao encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<PagamentoResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(pagamentoService.buscarPorId(id));
    }

    @Operation(summary = "Atualiza pagamento", description = "Atualiza um pagamento existente")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Pagamento atualizado"),
        @ApiResponse(responseCode = "400", description = "Dados invalidos"),
        @ApiResponse(responseCode = "404", description = "Pagamento nao encontrado")
    })
    @PutMapping("/{id}")
    public ResponseEntity<PagamentoResponseDTO> atualizar(
            @PathVariable Long id, @Valid @RequestBody PagamentoRequestDTO dto) {
        return ResponseEntity.ok(pagamentoService.atualizar(id, dto));
    }

    @Operation(summary = "Remove pagamento", description = "Remove um pagamento existente")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Pagamento removido"),
        @ApiResponse(responseCode = "404", description = "Pagamento nao encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        pagamentoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
