package ecomercespringboot.ecomercespringboot.resource;

import ecomercespringboot.ecomercespringboot.dto.request.EnderecoRequestDTO;
import ecomercespringboot.ecomercespringboot.dto.response.EnderecoResponseDTO;
import ecomercespringboot.ecomercespringboot.service.EnderecoService;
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
@RequestMapping("/api/enderecos")
@RequiredArgsConstructor
@Tag(name = "Enderecos", description = "Operacoes de CRUD de enderecos dos clientes")
public class EnderecoResource {

    private final EnderecoService enderecoService;

    @Operation(summary = "Cria endereco", description = "Cria um endereco associado a um cliente")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Endereco criado"),
        @ApiResponse(responseCode = "400", description = "Dados invalidos"),
        @ApiResponse(responseCode = "404", description = "Cliente nao encontrado")
    })
    @PostMapping
    public ResponseEntity<EnderecoResponseDTO> criar(@Valid @RequestBody EnderecoRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(enderecoService.criar(dto));
    }

    @Operation(summary = "Lista enderecos", description = "Retorna todos os enderecos cadastrados")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
    })
    @GetMapping
    public ResponseEntity<List<EnderecoResponseDTO>> listarTodos() {
        return ResponseEntity.ok(enderecoService.listarTodos());
    }

    @Operation(summary = "Busca endereco por id", description = "Retorna um endereco pelo identificador")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Endereco encontrado"),
        @ApiResponse(responseCode = "404", description = "Endereco nao encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<EnderecoResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(enderecoService.buscarPorId(id));
    }

    @Operation(summary = "Atualiza endereco", description = "Atualiza um endereco existente")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Endereco atualizado"),
        @ApiResponse(responseCode = "400", description = "Dados invalidos"),
        @ApiResponse(responseCode = "404", description = "Endereco nao encontrado")
    })
    @PutMapping("/{id}")
    public ResponseEntity<EnderecoResponseDTO> atualizar(
            @PathVariable Long id, @Valid @RequestBody EnderecoRequestDTO dto) {
        return ResponseEntity.ok(enderecoService.atualizar(id, dto));
    }

    @Operation(summary = "Remove endereco", description = "Remove um endereco existente")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Endereco removido"),
        @ApiResponse(responseCode = "404", description = "Endereco nao encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        enderecoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
