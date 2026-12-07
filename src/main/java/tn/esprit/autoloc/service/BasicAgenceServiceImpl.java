package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Utils;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.exception.MultipleChoicesException;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.repository.dto.AgenceVehiculesDTO;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BasicAgenceServiceImpl implements IAgenceService {

    private final AgenceRepository agenceRepository;

    @Override
    public boolean check(Agence agence, boolean isNew) {
        return Utils.isNotEmpty(agence.getNom()) && Utils.isNotEmpty(agence.getTelephone());
    }

    @Override
    public Agence create(Agence agence) {
        if (agence.getIdAgence() != null) {
            throw new IllegalArgumentException("identifiant non null!!!");
        }
        if (!check(agence, true)) {
            throw new IllegalArgumentException("certains champs sont invalides !!!");
        }
        return agenceRepository.save(agence);
    }

    @Override
    public Agence findById(Long id) {
        return agenceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Agence", String.valueOf(id)));
    }
    @Override
    public List<Agence> findAll() {
        return agenceRepository.findAll();
    }

    @Override
    public Agence update(Long id, Agence agence) {
        Agence existante = findById(id);
        if (!check(agence, true)) {
            throw new IllegalArgumentException("certains champs sont invalides !!!");
        }
        existante.setNom(agence.getNom());
        existante.setVille(agence.getVille());
        existante.setAdresse(agence.getAdresse());
        existante.setTelephone(agence.getTelephone());
        existante.setEmail(agence.getEmail());
        return agenceRepository.save(existante);
    }

    @Override
    public void deleteById(Long id) {
        findById(id);
        agenceRepository.deleteById(id);
    }

    @Override
    public boolean hasVehicules(Long id) {
        return !findById(id).getVehicules().isEmpty();
    }
    @Override
    public Agence findByNom(String nom) {
        List<Agence> agences = agenceRepository.findByNom(nom);

        if (agences.isEmpty()) {
            throw new ResourceNotFoundException("Agence", "nom", nom);
        }
        if (agences.size() > 1) {
            throw new MultipleChoicesException("Agence", "nom", nom);
        }
        return agences.get(0);
    }

    @Override
    public List<Agence> findByAdresseContaining(String adresse) {
        return agenceRepository.findByAdresseContainingIgnoreCase(adresse);
    }

    @Override
    public List<AgenceVehiculesDTO> findAgencesAvecNbVehicules() {
        return agenceRepository.findAgencesAvecNbVehicules();
    }
}
