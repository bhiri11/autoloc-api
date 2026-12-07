package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.calcul.VehiculeOffre;

@Service
public class AgenceSimulationServiceImpl implements IAgenceSimulationService {

    @Override
    public String simuler(Long idAgence, int nbJours, VehiculeOffre offre) {

        // Implémenter ici la logique de simulation

        return "Simulation effectuée";
    }
}