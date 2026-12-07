package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Utils;
import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.exception.MultipleChoicesException;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.VehiculeRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class VehiculeServiceImpl extends GenericServiceImpl<Vehicule, Long> implements IVehiculeService {

    private final VehiculeRepository vehiculeRepository;

    public VehiculeServiceImpl(VehiculeRepository repository) {
        super(repository);
        this.vehiculeRepository = repository;
    }

    @Override
    protected String getEntityName() {
        return "Vehicule";
    }

    @Override
    protected Long getId(Vehicule entity) {
        return entity.getIdVehicule();
    }

    @Override
    protected void setFields(Vehicule source, Vehicule target) {
        target.setImmatriculation(source.getImmatriculation());
        target.setMarque(source.getMarque());
        target.setModele(source.getModele());
        target.setStatut(source.getStatut());
        target.setCategorie(source.getCategorie());
        target.setTarifJournalier(source.getTarifJournalier());
    }

    @Override
    public boolean check(Vehicule e, boolean isNew) {
        return Utils.isNotEmpty(e.getImmatriculation())
                && Utils.isNotEmpty(e.getMarque())
                && Utils.isNotEmpty(e.getModele())
                && e.getStatut() != null
                && e.getCategorie() != null
                && e.getTarifJournalier() != null
                && e.getTarifJournalier().signum() >= 0;
    }

    public double calculTarif(Vehicule vehicule, int nbJours, VehiculeOffre offre) {
        var tarifJournalier = vehicule.getTarifJournalier().doubleValue();
        if (offre == VehiculeOffre.WEEKEND) {
            tarifJournalier *= 0.8;
        }
        if (offre == VehiculeOffre.LONGUE_DUREE) {
            tarifJournalier *= 0.75;
        }
        var total = tarifJournalier * nbJours;
        if (offre == VehiculeOffre.LONGUE_DUREE && total > 2000) {
            total *= 0.95;
        }
        return total;
    }

    // Q7 : JPA Keywords
    @Override
    public List<Vehicule> findByTarifMin(BigDecimal tarifMin) {
        return vehiculeRepository.findByTarifJournalierGreaterThanEqualOrderByTarifJournalierDesc(tarifMin);
    }

    // Q10 : JPQL, cas introuvable (404) et non unique (409)
    @Override
    public Vehicule findByImmatriculation(String immatriculation) {
        List<Vehicule> vehicules = vehiculeRepository.rechercherParImmatriculation(immatriculation);

        if (vehicules.isEmpty()) {
            throw new ResourceNotFoundException("Vehicule", "immatriculation", immatriculation);
        }
        if (vehicules.size() > 1) {
            throw new MultipleChoicesException("Vehicule", "immatriculation", immatriculation);
        }
        return vehicules.get(0);
    }

    // Q11 : JPQL
    @Override
    public List<Vehicule> findByEffectifAgenceMin(int effectif) {
        return vehiculeRepository.findByEffectifAgenceMin(effectif);
    }

    // Q12 : JPQL
    @Override
    public List<String> findAllMarques() {
        return vehiculeRepository.findAllMarques();
    }

    // Q13 : JPQL
    @Override
    public List<Vehicule> findByTarifSuperieurMoyenne() {
        return vehiculeRepository.findByTarifSuperieurMoyenne();
    }

    // Q16 : véhicule par défaut, la date en cours est utilisée dans l'immatriculation
    @Override
    public Vehicule creerVehiculeParDefaut() {
        Vehicule vehicule = new Vehicule();
        vehicule.setImmatriculation("DEF-" + LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE)
                + "-" + System.currentTimeMillis() % 10000);
        vehicule.setMarque("Marque par défaut");
        vehicule.setModele("Modèle par défaut");
        vehicule.setStatut(StatutVehicule.DISPONIBLE);
        vehicule.setCategorie(CategorieVehicule.CITADINE);
        vehicule.setTarifJournalier(new BigDecimal("50.00"));
        return create(vehicule);
    }
}
