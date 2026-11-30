package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.web.dto.PaiementDTO;
import tn.esprit.autoloc.web.mapper.PaiementMapper;
import tn.esprit.autoloc.service.IPaiementService;
import tn.esprit.autoloc.web.ErrorResponse;

import java.util.List;

@RestController
@RequestMapping("/paiements")
@Tag(name = "Paiements", description = "Consultation des paiements (lecture seule)")
public class PaiementController {

    private final IPaiementService paiementService;
    private final PaiementMapper paiementMapper;

    public PaiementController(IPaiementService paiementService, PaiementMapper paiementMapper) {
        this.paiementService = paiementService;
        this.paiementMapper = paiementMapper;
    }

    @Operation(summary = "Lister les paiements",
            description = "Retourne la liste complète des paiements")
    @ApiResponse(responseCode = "200", description = "Liste retournée avec succès")
    @GetMapping
    public List<PaiementDTO> findAll() {
        return paiementMapper.toDtoList(paiementService.findAll());
    }

    @Operation(summary = "Consulter un paiement",
            description = "Retourne le paiement correspondant à l'identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Paiement trouvé"),
            @ApiResponse(responseCode = "404", description = "Paiement introuvable",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @GetMapping("/{id}")
    public PaiementDTO findById(
            @Parameter(description = "Identifiant", example = "1")
            @PathVariable Long id) {
        return paiementMapper.toDto(paiementService.findById(id));
    }
}
