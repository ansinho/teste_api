package com.techitems.controller;

import com.techitems.dto.TechItemRequestDTO;
import com.techitems.dto.TechItemResponseDTO;
import com.techitems.service.TechItemService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tech-items")
@RequiredArgsConstructor
@Tag(name = "Tech Items", description = "API para gerenciamento de itens de tecnologia")
public class TechItemController {
    
    private final TechItemService service;
    
    @GetMapping
    @Operation(summary = "Listar todos os itens", description = "Retorna uma lista com todos os itens de tecnologia cadastrados")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso",
                content = @Content(mediaType = "application/json", 
                schema = @Schema(implementation = TechItemResponseDTO.class)))
    })
    public ResponseEntity<List<TechItemResponseDTO>> findAll() {
        List<TechItemResponseDTO> items = service.findAll();
        return ResponseEntity.ok(items);
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Buscar item por ID", description = "Retorna um item de tecnologia específico pelo ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Item encontrado com sucesso",
                content = @Content(mediaType = "application/json", 
                schema = @Schema(implementation = TechItemResponseDTO.class))),
        @ApiResponse(responseCode = "404", description = "Item não encontrado")
    })
    public ResponseEntity<TechItemResponseDTO> findById(
            @Parameter(description = "ID do item", required = true)
            @PathVariable Long id) {
        TechItemResponseDTO item = service.findById(id);
        return ResponseEntity.ok(item);
    }
    
    @PostMapping
    @Operation(summary = "Criar novo item", description = "Cria um novo item de tecnologia")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Item criado com sucesso",
                content = @Content(mediaType = "application/json", 
                schema = @Schema(implementation = TechItemResponseDTO.class))),
        @ApiResponse(responseCode = "400", description = "Dados inválidos")
    })
    public ResponseEntity<TechItemResponseDTO> create(
            @Parameter(description = "Dados do novo item", required = true)
            @Valid @RequestBody TechItemRequestDTO requestDTO) {
        TechItemResponseDTO createdItem = service.create(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdItem);
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Atualizar item", description = "Atualiza um item de tecnologia existente")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Item atualizado com sucesso",
                content = @Content(mediaType = "application/json", 
                schema = @Schema(implementation = TechItemResponseDTO.class))),
        @ApiResponse(responseCode = "404", description = "Item não encontrado"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos")
    })
    public ResponseEntity<TechItemResponseDTO> update(
            @Parameter(description = "ID do item", required = true)
            @PathVariable Long id,
            @Parameter(description = "Novos dados do item", required = true)
            @Valid @RequestBody TechItemRequestDTO requestDTO) {
        TechItemResponseDTO updatedItem = service.update(id, requestDTO);
        return ResponseEntity.ok(updatedItem);
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar item", description = "Remove um item de tecnologia do sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Item deletado com sucesso"),
        @ApiResponse(responseCode = "404", description = "Item não encontrado")
    })
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID do item", required = true)
            @PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/category/{category}")
    @Operation(summary = "Buscar por categoria", description = "Retorna todos os itens de uma categoria específica")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso",
                content = @Content(mediaType = "application/json", 
                schema = @Schema(implementation = TechItemResponseDTO.class)))
    })
    public ResponseEntity<List<TechItemResponseDTO>> findByCategory(
            @Parameter(description = "Categoria (NOTEBOOK, DESKTOP, TABLET, SMARTPHONE, ACCESSORY)", required = true)
            @PathVariable String category) {
        List<TechItemResponseDTO> items = service.findByCategory(category);
        return ResponseEntity.ok(items);
    }
    
    @GetMapping("/brand/{brand}")
    @Operation(summary = "Buscar por marca", description = "Retorna todos os itens de uma marca específica")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso",
                content = @Content(mediaType = "application/json", 
                schema = @Schema(implementation = TechItemResponseDTO.class)))
    })
    public ResponseEntity<List<TechItemResponseDTO>> findByBrand(
            @Parameter(description = "Nome da marca", required = true)
            @PathVariable String brand) {
        List<TechItemResponseDTO> items = service.findByBrand(brand);
        return ResponseEntity.ok(items);
    }
}
