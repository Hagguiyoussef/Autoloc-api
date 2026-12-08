package tn.esprit.autoloc.service;
import tn.esprit.autoloc.web.dto.VehiculeDto;
import tn.esprit.autoloc.domain.StatutVehicule;
import java.math.BigDecimal;

import java.util.List;
import tn.esprit.autoloc.domain.Vehicule;

public interface IVehiculeService {

    Vehicule create(Vehicule entite);

    Vehicule findById(Long id);

    List<Vehicule> findAll();

    Vehicule update(Long id, Vehicule entite);

    void deleteById(Long id);

    Vehicule affecterVehicule(Long idVehicule, Long idAgence);

    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);

    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    List<Vehicule> findByMarque(String marque);

    List<Vehicule> findByMarqueContaining(String texte);

    List<Vehicule> findByTarifSuperieurA(BigDecimal tarif);

    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);

    List<Vehicule> findDisponiblesParTarifCroissant();

    List<VehiculeDto> getVehiculesDtoByAgence(Long idAgence);

    List<Vehicule> getVehiculesByAgence(Long idAgence);
}
