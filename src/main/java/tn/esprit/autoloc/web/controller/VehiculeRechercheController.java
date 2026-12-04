package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.math.BigDecimal;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;

@Tag(name = "Recherche de véhicules", description = "Recherches par méthodes dérivées Spring Data JPA")
@RestController
@RequestMapping("/vehicules/recherche")
@RequiredArgsConstructor
public class VehiculeRechercheController {

    private final IVehiculeService vehiculeService;

    @Operation(summary = "Scénario 1 : véhicules d'une marque précise")
    @GetMapping("/marque")
    public List<Vehicule> parMarque(@Parameter(description = "Marque exacte") @RequestParam String marque) {
        return vehiculeService.findByMarque(marque);
    }

    @Operation(summary = "Scénario 5 : véhicules dont la marque contient un texte")
    @GetMapping("/marque-contient")
    public List<Vehicule> marqueContient(@Parameter(description = "Texte recherché") @RequestParam String texte) {
        return vehiculeService.findByMarqueContaining(texte);
    }

    @Operation(summary = "Scénario 8 : véhicules dont le tarif est supérieur à une valeur")
    @GetMapping("/tarif-superieur")
    public List<Vehicule> tarifSuperieur(@Parameter(description = "Tarif minimum exclu, en DT") @RequestParam BigDecimal tarif) {
        return vehiculeService.findByTarifSuperieurA(tarif);
    }

    @Operation(summary = "Scénario 11 : véhicules d'une marque ET d'un statut")
    @GetMapping("/marque-statut")
    public List<Vehicule> marqueEtStatut(@Parameter(description = "Marque exacte") @RequestParam String marque,
                                         @Parameter(description = "Statut du véhicule") @RequestParam StatutVehicule statut) {
        return vehiculeService.findByMarqueAndStatut(marque, statut);
    }

    @Operation(summary = "Scénario 17 : véhicules disponibles classés par tarif croissant")
    @GetMapping("/disponibles-tarif-croissant")
    public List<Vehicule> disponiblesTarifCroissant() {
        return vehiculeService.findDisponiblesParTarifCroissant();
    }
}