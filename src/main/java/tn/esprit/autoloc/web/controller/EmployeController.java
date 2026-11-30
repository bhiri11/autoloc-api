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
import tn.esprit.autoloc.web.dto.EmployeDTO;
import tn.esprit.autoloc.web.mapper.EmployeMapper;
import tn.esprit.autoloc.service.IEmployeService;
import tn.esprit.autoloc.web.ErrorResponse;

import java.util.List;

@RestController
@RequestMapping("/employes")
@Tag(name = "Employés", description = "Gestion des employés")
public class EmployeController {

    private final IEmployeService employeService;
    private final EmployeMapper employeMapper;

    public EmployeController(IEmployeService employeService, EmployeMapper employeMapper) {
        this.employeService = employeService;
        this.employeMapper = employeMapper;
    }

    @Operation(summary = "Lister les employés",
            description = "Retourne la liste complète des employés")
    @ApiResponse(responseCode = "200", description = "Liste retournée avec succès")
    @GetMapping
    public List<EmployeDTO> findAll() {
        return employeMapper.toDtoList(employeService.findAll());
    }

    @Operation(summary = "Consulter un employé",
            description = "Retourne le employé correspondant à l'identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Employé trouvé"),
            @ApiResponse(responseCode = "404", description = "Employé introuvable",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @GetMapping("/{id}")
    public EmployeDTO findById(
            @Parameter(description = "Identifiant", example = "1")
            @PathVariable Long id) {
        return employeMapper.toDto(employeService.findById(id));
    }

    @Operation(summary = "Ajouter un employé",
            description = "Crée un employé (l'identifiant doit être absent)")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Employé créé"),
            @ApiResponse(responseCode = "400", description = "Données invalides ou identifiant fourni",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmployeDTO create(@Valid @RequestBody EmployeDTO dto) {
        return employeMapper.toDto(employeService.create(employeMapper.toEntity(dto)));
    }

    @Operation(summary = "Modifier un employé",
            description = "Met à jour le employé correspondant à l'identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Employé modifié"),
            @ApiResponse(responseCode = "400", description = "Données invalides",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Employé introuvable",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PutMapping("/{id}")
    public EmployeDTO update(
            @Parameter(description = "Identifiant à modifier", example = "1")
            @PathVariable Long id,
            @Valid @RequestBody EmployeDTO dto) {
        return employeMapper.toDto(employeService.update(id, employeMapper.toEntity(dto)));
    }

    @Operation(summary = "Supprimer un employé",
            description = "Supprime le employé correspondant à l'identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Employé supprimé"),
            @ApiResponse(responseCode = "404", description = "Employé introuvable",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(
            @Parameter(description = "Identifiant à supprimer", example = "1")
            @PathVariable Long id) {
        employeService.deleteById(id);
    }
}
