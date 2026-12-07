package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    // Q7 : JPA Keywords - tarif >= valeur, trié du plus grand au plus petit
    List<Vehicule> findByTarifJournalierGreaterThanEqualOrderByTarifJournalierDesc(BigDecimal tarifMin);

    // Q10 : JPQL - véhicule par immatriculation
    @Query("SELECT v FROM Vehicule v WHERE v.immatriculation = :immatriculation")
    List<Vehicule> rechercherParImmatriculation(@Param("immatriculation") String immatriculation);

    // Q11 : JPQL - véhicules dont l'agence a au moins N employés (effectif)
    @Query("SELECT v FROM Vehicule v JOIN v.agence a WHERE SIZE(a.employes) >= :effectif")
    List<Vehicule> findByEffectifAgenceMin(@Param("effectif") int effectif);

    // Q12 : JPQL - liste des marques (sans doublon)
    @Query("SELECT DISTINCT v.marque FROM Vehicule v ORDER BY v.marque")
    List<String> findAllMarques();

    // Q13 : JPQL - véhicules dont le tarif est supérieur à la moyenne, du plus grand au plus petit
    @Query("""
            SELECT v FROM Vehicule v
            WHERE v.tarifJournalier > (SELECT AVG(v2.tarifJournalier) FROM Vehicule v2)
            ORDER BY v.tarifJournalier DESC
            """)
    List<Vehicule> findByTarifSuperieurMoyenne();
}
