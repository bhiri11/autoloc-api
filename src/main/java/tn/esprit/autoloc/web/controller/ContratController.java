package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.service.IContratService;
import tn.esprit.autoloc.web.ErrorResponse;

import java.util.List;

@RestController
@RequestMapping("/contrats")
@Tag(name = "Contrats", description = "Gestion des contrats")
public class ContratController {

    private final IContratService contratService;

    public ContratController(IContratService contratService) {
        this.contratService = contratService;
    }

    @Operation(summary = "Lister les contrats",
            description = "Retourne la liste complète des contrats")
    @ApiResponse(responseCode = "200", description = "Liste retournée avec succès")
    @GetMapping
    public List<Contrat> findAll() {
        return contratService.findAll();
    }

    @Operation(summary = "Contrats de l'année en cours",
            description = "Retourne les contrats dont la date de signature est dans l'année en cours (JPQL)")
    @ApiResponse(responseCode = "200", description = "Liste retournée avec succès")
    @GetMapping("/annee-courante")
    public List<Contrat> findContratsAnneeEnCours() {
        return contratService.findContratsAnneeEnCours();
    }

    @Operation(summary = "Consulter un contrat",
            description = "Retourne le contrat correspondant à l'identifiant")
            @ApiResponse(responseCode = "200", description = "Contrat trouvé")
            @ApiResponse(responseCode = "404", description = "Contrat introuvable",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @GetMapping("/{id}")
    public Contrat findById(
            @Parameter(description = "Identifiant", example = "1")
            @PathVariable Long id) {
        return contratService.findById(id);
    }

    @Operation(summary = "Ajouter un contrat",
            description = "Crée un contrat (l'identifiant doit être absent)")
            @ApiResponse(responseCode = "201", description = "Contrat créé")
            @ApiResponse(responseCode = "400", description = "Données invalides ou identifiant fourni",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Contrat create(@Valid @RequestBody Contrat contrat) {
        return contratService.create(contrat);
    }

    @Operation(summary = "Modifier un contrat",
            description = "Met à jour le contrat correspondant à l'identifiant")
            @ApiResponse(responseCode = "200", description = "Contrat modifié")
            @ApiResponse(responseCode = "400", description = "Données invalides",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
            @ApiResponse(responseCode = "404", description = "Contrat introuvable",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @PutMapping("/{id}")
    public Contrat update(
            @Parameter(description = "Identifiant à modifier", example = "1")
            @PathVariable Long id,
            @Valid @RequestBody Contrat contrat) {
        return contratService.update(id, contrat);
    }

    @Operation(summary = "Supprimer un contrat",
            description = "Supprime le contrat correspondant à l'identifiant")
            @ApiResponse(responseCode = "204", description = "Contrat supprimé")
            @ApiResponse(responseCode = "404", description = "Contrat introuvable",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(
            @Parameter(description = "Identifiant à supprimer", example = "1")
            @PathVariable Long id) {
        contratService.deleteById(id);
    }
}
