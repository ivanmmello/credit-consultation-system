package com.creditconsultation.controller;

import com.creditconsultation.dto.CreditResponseDto;
import com.creditconsultation.service.CreditService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/creditos")
@CrossOrigin(origins = "*")
@Validated
@Tag(name = "Créditos", description = "API para consulta de créditos constituídos")
public class CreditController {
    
    private static final Logger logger = LoggerFactory.getLogger(CreditController.class);
    
    private final CreditService creditService;
    
    public CreditController(CreditService creditService) {
        this.creditService = creditService;
    }

    @Operation(
        summary = "Buscar créditos por número da NFS-e",
        description = "Retorna uma lista de créditos constituídos com base no número da NFS-e"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Créditos encontrados com sucesso",
                    content = @Content(schema = @Schema(implementation = CreditResponseDto.class))),
        @ApiResponse(responseCode = "404", description = "Nenhum crédito encontrado para a NFS-e informada"),
        @ApiResponse(responseCode = "400", description = "Número da NFS-e inválido"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    @GetMapping("/{nfseNumber}")
    public ResponseEntity<List<CreditResponseDto>> getCreditsByNfseNumber(
            @Parameter(description = "Número identificador da NFS-e", required = true)
            @PathVariable 
            @NotBlank(message = "Número da NFS-e é obrigatório")
            @Size(max = 50, message = "Número da NFS-e não pode ter mais de 50 caracteres")
            String nfseNumber) {
        
        logger.info("Recebida requisição para buscar créditos por NFS-e: {}", nfseNumber);
        
        List<CreditResponseDto> credits = creditService.findCreditsByNfseNumber(nfseNumber.trim());
        
        logger.info("Retornando {} créditos para NFS-e: {}", credits.size(), nfseNumber);
        return ResponseEntity.ok(credits);
    }

    @Operation(
        summary = "Buscar crédito por número do crédito",
        description = "Retorna os detalhes de um crédito constituído específico com base no número do crédito"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Crédito encontrado com sucesso",
                    content = @Content(schema = @Schema(implementation = CreditResponseDto.class))),
        @ApiResponse(responseCode = "404", description = "Crédito não encontrado"),
        @ApiResponse(responseCode = "400", description = "Número do crédito inválido"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    @GetMapping("/credito/{creditNumber}")
    public ResponseEntity<CreditResponseDto> getCreditByCreditNumber(
            @Parameter(description = "Número identificador do crédito constituído", required = true)
            @PathVariable 
            @NotBlank(message = "Número do crédito é obrigatório")
            @Size(max = 50, message = "Número do crédito não pode ter mais de 50 caracteres")
            String creditNumber) {
        
        logger.info("Recebida requisição para buscar crédito: {}", creditNumber);
        
        CreditResponseDto credit = creditService.findCreditByCreditNumber(creditNumber.trim());
        
        logger.info("Crédito encontrado: {}", creditNumber);
        return ResponseEntity.ok(credit);
    }
    
    @Operation(
        summary = "Verificar existência de crédito",
        description = "Verifica se existe um crédito com o número informado"
    )
    @GetMapping("/credito/{creditNumber}/exists")
    public ResponseEntity<Boolean> checkCreditExists(
            @Parameter(description = "Número identificador do crédito constituído", required = true)
            @PathVariable 
            @NotBlank(message = "Número do crédito é obrigatório")
            @Size(max = 50, message = "Número do crédito não pode ter mais de 50 caracteres")
            String creditNumber) {
        
        boolean exists = creditService.existsCreditByNumber(creditNumber.trim());
        return ResponseEntity.ok(exists);
    }
    
    @Operation(
        summary = "Contar créditos por NFS-e",
        description = "Retorna a quantidade de créditos associados a uma NFS-e"
    )
    @GetMapping("/{nfseNumber}/count")
    public ResponseEntity<Long> countCreditsByNfseNumber(
            @Parameter(description = "Número identificador da NFS-e", required = true)
            @PathVariable 
            @NotBlank(message = "Número da NFS-e é obrigatório")
            @Size(max = 50, message = "Número da NFS-e não pode ter mais de 50 caracteres")
            String nfseNumber) {
        
        long count = creditService.countCreditsByNfseNumber(nfseNumber.trim());
        return ResponseEntity.ok(count);
    }
}