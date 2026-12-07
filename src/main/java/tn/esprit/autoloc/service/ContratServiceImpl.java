package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.repository.ContratRepository;

import java.time.Year;
import java.util.List;

@Service
public class ContratServiceImpl extends GenericServiceImpl<Contrat, Long> implements IContratService {

    private final ContratRepository contratRepository;

    public ContratServiceImpl(ContratRepository repository) {
        super(repository);
        this.contratRepository = repository;
    }

    @Override
    protected String getEntityName() {
        return "Contrat";
    }

    @Override
    protected Long getId(Contrat entity) {
        return entity.getIdContrat();
    }

    @Override
    protected void setFields(Contrat source, Contrat target) {
        target.setDateSignature(source.getDateSignature());
        target.setMontantTotal(source.getMontantTotal());
        target.setValide(source.isValide());
    }

    @Override
    public boolean check(Contrat e, boolean isNew) {
        return e.getDateSignature() != null
                && e.getMontantTotal() != null
                && e.getMontantTotal().signum() >= 0;
    }

    // Q17 : contrats signés pendant l'année en cours
    @Override
    public List<Contrat> findContratsAnneeEnCours() {
        return contratRepository.findByAnneeSignature(Year.now().getValue());
    }
}
