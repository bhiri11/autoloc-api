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
import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.repository.dto.AgenceVehiculesDTO;
import tn.esprit.autoloc.service.IAgenceService;
import tn.esprit.autoloc.service.IAgenceSimulationService;
import tn.esprit.autoloc.web.ErrorResponse;
import tn.esprit.autoloc.web.Mapper.AgenceMapper;
import tn.esprit.autoloc.web.dto.AgenceDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@RestController
@RequestMapping("/agences")
@Tag(name = "Agences", description = "Gestion des agences de location")
public class AgenceController {

    private final IAgenceService agenceService;
    private final IAgenceSimulationService simulationService;
    private final AgenceMapper agenceMapper;

    // Injection des dépendances par constructeur
    public AgenceController(IAgenceService agenceService,
                            IAgenceSimulationService simulationService,
                            AgenceMapper agenceMapper) {
        this.agenceService = agenceService;
        this.simulationService = simulationService;
        this.agenceMapper = agenceMapper;
    }

    @Operation(summary = "Lister les agences",
            description = "Retourne la liste complète des agences")
    @ApiResponse(responseCode = "200", description = "Liste retournée avec succès")
    @GetMapping
    public List<Agence> findAll() {
        return agenceService.findAll();
    }

    @Operation(summary = "Consulter une agence",
            description = "Retourne l'agence correspondant à l'identifiant")
    @ApiResponse(responseCode = "200", description = "Agence trouvée")
    @ApiResponse(responseCode = "404", description = "Agence introuvable",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @GetMapping("/{id}")
    public Agence findById(
            @Parameter(description = "Identifiant de l'agence", example = "1")
            @PathVariable Long id) {
        return agenceService.findById(id);
    }

    @Operation(summary = "Rechercher une agence par nom",
            description = "Retourne l'agence dont le nom est exact")
    @ApiResponse(responseCode = "200", description = "Agence trouvée")
    @ApiResponse(responseCode = "404", description = "Agence introuvable",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "409", description = "Plusieurs agences avec ce nom",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @GetMapping("/findByNom")
    public AgenceDTO findByNom(
            @Parameter(description = "Nom exact de l'agence", example = "Agence Tunis")
            @RequestParam String nom) {
        return agenceMapper.toDto(agenceService.findByNom(nom));
    }

    @Operation(summary = "Rechercher des agences par adresse",
            description = "Retourne les agences dont l'adresse contient le texte fourni (sans tenir compte de la casse)")
    @ApiResponse(responseCode = "200", description = "Liste retournée (éventuellement vide)")
    @GetMapping("/findByAdresse")
    public List<AgenceDTO> findByAdresse(
            @Parameter(description = "Partie de l'adresse", example = "Habib Bourguiba")
            @RequestParam String adresse) {
        return agenceMapper.toDtoList(agenceService.findByAdresseContaining(adresse));
    }

    @Operation(summary = "Nombre de véhicules par agence",
            description = "Retourne chaque agence avec le nombre de ses véhicules")
    @ApiResponse(responseCode = "200", description = "Liste retournée avec succès")
    @GetMapping("/nb-vehicules")
    public List<AgenceVehiculesDTO> findAgencesAvecNbVehicules() {
        return agenceService.findAgencesAvecNbVehicules();
    }

    @Operation(
            summary = "Ajouter une agence",
            description = "Crée une nouvelle agence (l'identifiant doit être absent)"
    )
    @ApiResponse(responseCode = "201", description = "Agence créée")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Agence create(@Valid @RequestBody Agence agence) {
        return agenceService.create(agence);
    }
    @Operation(summary = "Modifier une agence",
            description = "Met à jour l'agence correspondant à l'identifiant")
    @ApiResponse(responseCode = "200", description = "Agence modifiée")
    @ApiResponse(responseCode = "400", description = "Données invalides",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "404", description = "Agence introuvable",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @PutMapping("/{id}")
    public Agence update(
            @Parameter(description = "Identifiant de l'agence à modifier", example = "1")
            @PathVariable Long id,
            @Valid @RequestBody Agence agence) {
        return agenceService.update(id, agence);
    }

    @Operation(summary = "Supprimer une agence",
            description = "Supprime l'agence correspondant à l'identifiant")
    @ApiResponse(responseCode = "204", description = "Agence supprimée")
    @ApiResponse(responseCode = "404", description = "Agence introuvable",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(
            @Parameter(description = "Identifiant de l'agence à supprimer", example = "1")
            @PathVariable Long id) {
        agenceService.deleteById(id);
    }

    @Operation(summary = "Simuler une agence",
            description = "Retourne un rapport textuel (en-tête et total des tarifs) pour un nombre de jours et une offre")
    @ApiResponse(responseCode = "200", description = "Rapport généré")
    @ApiResponse(responseCode = "404", description = "Agence introuvable",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @GetMapping("/{id}/simuler")
    public String simuler(
            @Parameter(description = "Identifiant de l'agence", example = "1")
            @PathVariable Long id,
            @Parameter(description = "Nombre de jours de location", example = "30")
            @RequestParam int nbJours,
            @Parameter(description = "Type d'offre : STANDARD, WEEKEND ou LONGUE_DUREE", example = "STANDARD")
            @RequestParam VehiculeOffre offre) {
        return simulationService.simuler(id, nbJours, offre);
    }
}