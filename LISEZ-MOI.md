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

# Atelier ASI chap. 10 : DTO & Validators

## Partie I : DTO + MapStruct
- `pom.xml` : dépendance `mapstruct` + `mapstruct-processor` et `lombok-mapstruct-binding` dans `annotationProcessorPaths` (ordre : Lombok, binding, MapStruct)
- `web/dto` : un DTO par entité (`AgenceDTO`, `VehiculeDTO`, `ClientDTO`, `EmployeDTO`, `EquipementDTO`, `MaintenanceDTO`, `ReservationDTO`, `ContratDTO`, `PaiementDTO`), sans les associations JPA
- `web/mapper` : `MapperConfiguration` (componentModel spring) + un mapper MapStruct par entité (`toDto`, `toEntity`, `toDtoList`, `toEntityList`)
- Les 9 contrôleurs reçoivent et renvoient des DTO : plus aucune entité JPA exposée (anomalie POJO résolue)

## Partie II : Validation
- Dépendance `spring-boot-starter-validation` (déjà présente)
- Contraintes Jakarta Validation avec messages en français sur tous les DTO (`@NotBlank`, `@NotNull`, `@Size`, `@Pattern`, `@Email`, `@Past`, `@PositiveOrZero`)
- `@Valid` sur les `@RequestBody` de création et de modification
- `GlobalExceptionHandler` : un échec de validation renvoie 400 avec `message` et `errors` (champ -> message), voir `ValidationErrorResponse`
- Postman : nouveau dossier "Validation DTO (chap. 10)" (4 requêtes attendues en 400)

## Compiler et lancer
```
mvn clean install -DskipTests
mvn spring-boot:run
```
(`AgenceTests` contient des `Assertions.fail` volontaires d'affichage et nécessite MariaDB : d'où `-DskipTests`.)
Swagger : http://localhost:8081/api/swagger-ui.html

