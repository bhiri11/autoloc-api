package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.web.dto.EquipementDTO;
import tn.esprit.autoloc.web.mapper.EquipementMapper;
import tn.esprit.autoloc.service.IEquipementService;
import tn.esprit.autoloc.web.ErrorResponse;

import java.util.List;

@RestController
@RequestMapping("/equipements")
@Tag(name = "Équipements", description = "Gestion des équipements")
public class EquipementController {

    private final IEquipementService equipementService;
    private final EquipementMapper equipementMapper;

    public EquipementController(IEquipementService equipementService, EquipementMapper equipementMapper) {
        this.equipementService = equipementService;
        this.equipementMapper = equipementMapper;
    }

    @Operation(summary = "Lister les équipements",
            description = "Retourne la liste complète des équipements")
    @ApiResponse(responseCode = "200", description = "Liste retournée avec succès")
    @GetMapping
    public List<EquipementDTO> findAll() {
        return equipementMapper.toDtoList(equipementService.findAll());
    }

    @Operation(summary = "Consulter un équipement",
            description = "Retourne le équipement correspondant à l'identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Équipement trouvé"),
            @ApiResponse(responseCode = "404", description = "Équipement introuvable",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @GetMapping("/{id}")
    public EquipementDTO findById(
            @Parameter(description = "Identifiant", example = "1")
            @PathVariable Long id) {
        return equipementMapper.toDto(equipementService.findById(id));
    }

    @Operation(summary = "Ajouter un équipement",
            description = "Crée un équipement (l'identifiant doit être absent)")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Équipement créé"),
            @ApiResponse(responseCode = "400", description = "Données invalides ou identifiant fourni",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EquipementDTO create(@Valid @RequestBody EquipementDTO dto) {
        return equipementMapper.toDto(equipementService.create(equipementMapper.toEntity(dto)));
    }

    @Operation(summary = "Modifier un équipement",
            description = "Met à jour le équipement correspondant à l'identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Équipement modifié"),
            @ApiResponse(responseCode = "400", description = "Données invalides",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Équipement introuvable",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PutMapping("/{id}")
    public EquipementDTO update(
            @Parameter(description = "Identifiant à modifier", example = "1")
            @PathVariable Long id,
            @Valid @RequestBody EquipementDTO dto) {
        return equipementMapper.toDto(equipementService.update(id, equipementMapper.toEntity(dto)));
    }

    @Operation(summary = "Supprimer un équipement",
            description = "Supprime le équipement correspondant à l'identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Équipement supprimé"),
            @ApiResponse(responseCode = "404", description = "Équipement introuvable",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(
            @Parameter(description = "Identifiant à supprimer", example = "1")
            @PathVariable Long id) {
        equipementService.deleteById(id);
    }
}
