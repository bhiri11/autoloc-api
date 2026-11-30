package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Utils;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.repository.ClientRepository;

@Service
public class ClientServiceImpl extends GenericServiceImpl<Client, Long> implements IClientService {

    public ClientServiceImpl(ClientRepository repository) {
        super(repository);
    }

    @Override
    protected String getEntityName() {
        return "Client";
    }

    @Override
    protected Long getId(Client entity) {
        return entity.getIdClient();
    }

    @Override
    protected void setFields(Client source, Client target) {
        target.setNom(source.getNom());
        target.setPrenom(source.getPrenom());
        target.setCin(source.getCin());
        target.setTelephone(source.getTelephone());
        target.setEmail(source.getEmail());
        target.setNumeroPermis(source.getNumeroPermis());
        target.setDateNaissance(source.getDateNaissance());
    }

    @Override
    public boolean check(Client e, boolean isNew) {
        return Utils.isNotEmpty(e.getNom())
                && Utils.isNotEmpty(e.getPrenom())
                && Utils.isNotEmpty(e.getCin())
                && Utils.isNotEmpty(e.getTelephone())
                && Utils.isNotEmpty(e.getEmail())
                && Utils.isNotEmpty(e.getNumeroPermis())
                && e.getDateNaissance() != null;
    }
}
