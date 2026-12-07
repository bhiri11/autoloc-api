package tn.esprit.autoloc.repository.dto;

/**
 * DTO de la couche des dépôts : une agence et le nombre de ses véhicules.
 * Construit directement par la requête JPQL (constructor expression).
 */
public record AgenceVehiculesDTO(Long idAgence, String nom, String ville, Long nbVehicules) {
}
