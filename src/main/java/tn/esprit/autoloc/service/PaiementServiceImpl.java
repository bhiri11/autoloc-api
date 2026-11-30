package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Utils;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.repository.PaiementRepository;

@Service
public class PaiementServiceImpl extends GenericServiceImpl<Paiement, Long> implements IPaiementService {

    public PaiementServiceImpl(PaiementRepository repository) {
        super(repository);
    }

    @Override
    protected String getEntityName() {
        return "Paiement";
    }

    @Override
    protected Long getId(Paiement entity) {
        return entity.getIdPaiement();
    }

    @Override
    protected void setFields(Paiement source, Paiement target) {
        target.setMontant(source.getMontant());
        target.setDatePaiement(source.getDatePaiement());
        target.setModePaiement(source.getModePaiement());
        target.setStatut(source.getStatut());
    }

    @Override
    public boolean check(Paiement e, boolean isNew) {
        return e.getMontant() != null
                && e.getMontant().signum() >= 0
                && e.getDatePaiement() != null
                && e.getModePaiement() != null
                && e.getStatut() != null;
    }
}
