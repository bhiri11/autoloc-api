package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Utils;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.VehiculeRepository;

@Service
public class VehiculeServiceImpl extends GenericServiceImpl<Vehicule, Long> implements IVehiculeService {

    public VehiculeServiceImpl(VehiculeRepository repository) {
        super(repository);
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
}
