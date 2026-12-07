
package tn.esprit.autoloc.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Utils;
import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.exception.MultipleChoicesException;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IAgenceRepository;

import java.util.List;

@Service
@Primary
@Qualifier("basicAgenceServiceImpl")
public abstract class AgenceServiceImpl extends GenericServiceImpl<Agence, Long> implements IAgenceService {

    private final IVehiculeService vehiculeService;
    private IAgenceRepository getRepository() {
        return (IAgenceRepository) repository;
    }


    // Constructeur protégé pour respecter la règle SonarQube S5993
    protected AgenceServiceImpl(IAgenceRepository repository, IVehiculeService vehiculeService) {
        super(repository);
        this.vehiculeService = vehiculeService;
    }

    @Override
    protected String getEntityName() {
        return "Agence";
    }

    @Override
    protected Long getId(Agence entity) {
        return entity.getIdAgence();
    }

    @Override
    protected void setFields(Agence source, Agence target) {
        target.setNom(source.getNom());
        target.setVille(source.getVille());
        target.setAdresse(source.getAdresse());
        target.setTelephone(source.getTelephone());
        target.setEmail(source.getEmail());
    }

    @Override
    public boolean check(Agence agence, boolean isNew) {
        return Utils.isNotEmpty(agence.getNom())
                && Utils.isNotEmpty(agence.getTelephone());
    }

    @Override
    public boolean hasVehicules(Long id) {
        return repository.findById(id)
                .map(agence -> !agence.getVehicules().isEmpty())
                .orElse(false);
    }

    public String simuler(Agence agence, int nbJours, VehiculeOffre offre) {
        StringBuilder rapport = new StringBuilder();

        rapport.append("id :  " + agence.getIdAgence()
                + "Nom : " + agence.getNom()
                + " nom tel : " + agence.getTelephone());

        double total = 0;

        for (Vehicule vehicule : agence.getVehicules()) {
            total += vehiculeService.calculTarif(vehicule, nbJours, offre);
        }

        rapport.append(" total :" + total);

        return rapport.toString();
    }
    @Override
    public Agence findByNom(String nom) {
        List<Agence> agences = getRepository().findByNom(nom);

        if (agences.isEmpty()) {
            throw new ResourceNotFoundException("Agence", "nom", nom);
        }

        if (agences.size() > 1) {
            throw new MultipleChoicesException("Agence", "nom", nom);
        }

        return agences.get(0);
    }
}
