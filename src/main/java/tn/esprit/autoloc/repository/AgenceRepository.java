package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.repository.dto.AgenceVehiculesDTO;

import java.util.List;

public interface AgenceRepository extends JpaRepository<Agence, Long> {

    // Q3 : JPA Keywords - recherche par nom exact
    List<Agence> findByNom(String nom);

    // Q6 : JPA Keywords - partie de l'adresse (insensible à la casse)
    List<Agence> findByAdresseContainingIgnoreCase(String adresse);

    // Q14/Q15 : JPQL - chaque agence avec le nombre de ses véhicules
    @Query("""
            SELECT new tn.esprit.autoloc.repository.dto.AgenceVehiculesDTO(
                a.idAgence, a.nom, a.ville, COUNT(v))
            FROM Agence a LEFT JOIN a.vehicules v
            GROUP BY a.idAgence, a.nom, a.ville
            ORDER BY a.nom
            """)
    List<AgenceVehiculesDTO> findAgencesAvecNbVehicules();
}
