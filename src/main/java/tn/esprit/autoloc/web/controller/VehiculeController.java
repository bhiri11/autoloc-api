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
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;
import tn.esprit.autoloc.web.ErrorResponse;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/vehicules")
@Tag(name = "Véhicules", description = "Gestion des véhicules")
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    public VehiculeController(IVehiculeService vehiculeService) {
        this.vehiculeService = vehiculeService;
    }

    @Operation(summary = "Lister les véhicules",
            description = "Retourne la liste complète des véhicules")
    @ApiResponse(responseCode = "200", description = "Liste retournée avec succès")
    @GetMapping
    public List<Vehicule> findAll() {
        return vehiculeService.findAll();
    }

    @Operation(summary = "Véhicules dont le tarif est supérieur ou égal à une valeur",
            description = "Résultat trié du plus grand au plus petit tarif journalier (JPA Keywords)")
    @ApiResponse(responseCode = "200", description = "Liste retournée avec succès")
    @GetMapping("/tarif-min")
    public List<Vehicule> findByTarifMin(
            @Parameter(description = "Tarif journalier minimum", example = "100")
            @RequestParam BigDecimal tarif) {
        return vehiculeService.findByTarifMin(tarif);
    }

    @Operation(summary = "Véhicule par immatriculation",
            description = "Retourne le véhicule dont l'immatriculation est fournie (JPQL)")
    @ApiResponse(responseCode = "200", description = "Véhicule trouvé")
    @ApiResponse(responseCode = "404", description = "Véhicule introuvable",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "409", description = "Plusieurs véhicules avec cette immatriculation",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @GetMapping("/immatriculation")
    public Vehicule findByImmatriculation(
            @Parameter(description = "Immatriculation exacte", example = "123 TUN 4567")
            @RequestParam String immatriculation) {
        return vehiculeService.findByImmatriculation(immatriculation);
    }

    @Operation(summary = "Véhicules selon l'effectif de leur agence",
            description = "Retourne les véhicules dont l'agence a au moins le nombre d'employés indiqué (JPQL)")
    @ApiResponse(responseCode = "200", description = "Liste retournée avec succès")
    @GetMapping("/agence-effectif")
    public List<Vehicule> findByEffectifAgenceMin(
            @Parameter(description = "Nombre minimum d'employés de l'agence", example = "3")
            @RequestParam int effectif) {
        return vehiculeService.findByEffectifAgenceMin(effectif);
    }

    @Operation(summary = "Lister les marques",
            description = "Retourne la liste des marques de véhicules, sans doublon (JPQL)")
    @ApiResponse(responseCode = "200", description = "Liste retournée avec succès")
    @GetMapping("/marques")
    public List<String> findAllMarques() {
        return vehiculeService.findAllMarques();
    }

    @Operation(summary = "Véhicules au-dessus du tarif moyen",
            description = "Retourne les véhicules dont le tarif journalier dépasse la moyenne, du plus grand au plus petit (JPQL)")
    @ApiResponse(responseCode = "200", description = "Liste retournée avec succès")
    @GetMapping("/tarif-superieur-moyenne")
    public List<Vehicule> findByTarifSuperieurMoyenne() {
        return vehiculeService.findByTarifSuperieurMoyenne();
    }

    @Operation(summary = "Ajouter un véhicule par défaut",
            description = "Crée un véhicule par défaut dont l'immatriculation contient la date en cours")
    @ApiResponse(responseCode = "201", description = "Véhicule par défaut créé")
    @PostMapping("/defaut")
    @ResponseStatus(HttpStatus.CREATED)
    public Vehicule creerVehiculeParDefaut() {
        return vehiculeService.creerVehiculeParDefaut();
    }

    @Operation(summary = "Consulter un véhicule",
            description = "Retourne le véhicule correspondant à l'identifiant")
            @ApiResponse(responseCode = "200", description = "Véhicule trouvé")
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @GetMapping("/{id}")
    public Vehicule findById(
            @Parameter(description = "Identifiant", example = "1")
            @PathVariable Long id) {
        return vehiculeService.findById(id);
    }

    @Operation(summary = "Ajouter un véhicule",
            description = "Crée un véhicule (l'identifiant doit être absent)")
            @ApiResponse(responseCode = "201", description = "Véhicule créé")
            @ApiResponse(responseCode = "400", description = "Données invalides ou identifiant fourni",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Vehicule create(@Valid @RequestBody Vehicule vehicule) {
        return vehiculeService.create(vehicule);
    }

    @Operation(summary = "Modifier un véhicule",
            description = "Met à jour le véhicule correspondant à l'identifiant")
            @ApiResponse(responseCode = "200", description = "Véhicule modifié")
            @ApiResponse(responseCode = "400", description = "Données invalides",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @PutMapping("/{id}")
    public Vehicule update(
            @Parameter(description = "Identifiant à modifier", example = "1")
            @PathVariable Long id,
            @Valid @RequestBody Vehicule vehicule) {
        return vehiculeService.update(id, vehicule);
    }

    @Operation(summary = "Supprimer un véhicule",
            description = "Supprime le véhicule correspondant à l'identifiant")
            @ApiResponse(responseCode = "204", description = "Véhicule supprimé")
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(
            @Parameter(description = "Identifiant à supprimer", example = "1")
            @PathVariable Long id) {
        vehiculeService.deleteById(id);
    }
}
