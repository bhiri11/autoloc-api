package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Utils;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.repository.EmployeRepository;

@Service
public class EmployeServiceImpl extends GenericServiceImpl<Employe, Long> implements IEmployeService {

    public EmployeServiceImpl(EmployeRepository repository) {
        super(repository);
    }

    @Override
    protected String getEntityName() {
        return "Employe";
    }

    @Override
    protected Long getId(Employe entity) {
        return entity.getIdEmploye();
    }

    @Override
    protected void setFields(Employe source, Employe target) {
        target.setNom(source.getNom());
        target.setPrenom(source.getPrenom());
        target.setEmail(source.getEmail());
        target.setTelephone(source.getTelephone());
        target.setPoste(source.getPoste());
        target.setDateEmbauche(source.getDateEmbauche());
    }

    @Override
    public boolean check(Employe e, boolean isNew) {
        return Utils.isNotEmpty(e.getNom())
                && Utils.isNotEmpty(e.getPrenom())
                && Utils.isNotEmpty(e.getEmail())
                && Utils.isNotEmpty(e.getTelephone())
                && e.getPoste() != null
                && e.getDateEmbauche() != null;
    }
}
