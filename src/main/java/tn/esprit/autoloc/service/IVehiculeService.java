package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;
@Service
public interface IVehiculeService extends IGenericService<Vehicule, Long> {
    double calculTarif( Vehicule vehicule , int nbJours, VehiculeOffre offre);

    List<Vehicule> findByTarifMin(BigDecimal tarifMin);

    Vehicule findByImmatriculation(String immatriculation);

    List<Vehicule> findByEffectifAgenceMin(int effectif);

    List<String> findAllMarques();

    List<Vehicule> findByTarifSuperieurMoyenne();

    Vehicule creerVehiculeParDefaut();
}
