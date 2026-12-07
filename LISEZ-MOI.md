# Ce qui a été ajouté / corrigé (atelier ASI chap. 6)

## Ajouté
- 7 repositories (Client, Contrat, Employe, Equipement, Maintenance, Paiement, Reservation) : `JpaRepository`
- 8 interfaces `IXxxService extends IGenericService<Xxx, Long>`
- 8 classes `XxxServiceImpl` (@Service, héritent de `GenericServiceImpl`, avec `check` et `setFields`)
- 8 contrôleurs dans `web/controller` (Paiement en lecture seule), documentés SpringDoc
- `web/OpenApiConfig.java` (Q27)
- `postman/` : collection AutoLoc-API (77 requêtes) + environnement `local`

## Corrigé
- `ClientController` n'avait pas de ligne `package`
- `@JsonIgnore` sur les associations (Agence.employes, Employe.agence, Reservation.*, Contrat.reservation,
  Paiement.contrat, Maintenance.vehicule, Equipement.vehicules) : évite les boucles JSON et les proxys LAZY (500)
- `GlobalExceptionHandler` : 400 (JSON mal formé), 404 (route inconnue), 405 (méthode interdite), 409 (contrainte d'intégrité)
- `AgenceServiceImpl.hasVehicules` renvoie maintenant la vraie valeur

## Utilisation de Postman
1. Importer `postman/AutoLoc-API.postman_collection.json` et `postman/local.postman_environment.json`
2. Activer l'environnement `local`
3. Clic droit sur un dossier > Run folder (l'ordre compte : Ajout-sans-id crée l'objet utilisé ensuite)

---

# Atelier ASI chap. 11 : Keywords & JPQL

## Partie I (JPA Keywords)
- `ResourceNotFoundException` : constructeur `(ressource, attribut, Object valeur)` pour tout type de valeur
- `MultipleChoicesException` (nouvelle) : traitée globalement par `GlobalExceptionHandler` -> HTTP 409
- `AgenceRepository.findByNom` + `AgenceService.findByNom` : 200 / 404 (introuvable) / 409 (non unique)
- `AgenceRepository.findByAdresseContainingIgnoreCase` : `GET /agences/findByAdresse?adresse=...`
- `VehiculeRepository.findByTarifJournalierGreaterThanEqualOrderByTarifJournalierDesc` : `GET /vehicules/tarif-min?tarif=...`

## Partie II (JPQL)
| Question | Endpoint |
|---|---|
| Q10 véhicule par immatriculation (404 si introuvable) | `GET /vehicules/immatriculation?immatriculation=...` |
| Q11 véhicules dont l'agence a au moins N employés (effectif) | `GET /vehicules/agence-effectif?effectif=N` |
| Q12 liste des marques | `GET /vehicules/marques` |
| Q13 véhicules au-dessus du tarif moyen, tri décroissant | `GET /vehicules/tarif-superieur-moyenne` |
| Q14 DTO `AgenceVehiculesDTO` (couche dépôts, `repository/dto`) | - |
| Q15 agences avec leur nombre de véhicules | `GET /agences/nb-vehicules` |
| Q16 véhicule par défaut (date en cours dans l'immatriculation) | `POST /vehicules/defaut` |
| Q17 contrats signés dans l'année en cours | `GET /contrats/annee-courante` |

## Corrections apportées
- `findByNom` en `GET` (au lieu de `POST`), annotations Swagger dupliquées supprimées
- cas « plusieurs agences » : 409 (avant : 400 via `IllegalArgumentException`)
- message 404 correct (« introuvable avec nom = ... »)

## Postman
Dossier **Chap11 - Keywords & JPQL** dans la collection : exécuter avec *Run folder* (les requêtes « 00 - Préparation » créent les données, l'ordre compte).
