package tn.esprit.autoloc.repository;
import tn.esprit.autoloc.web.dto.VehiculeDto;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.domain.StatutVehicule;
import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Vehicule;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    boolean existsByImmatriculationIgnoreCase(String immatriculation);

    boolean existsByImmatriculationIgnoreCaseAndIdVehiculeNot(String immatriculation, Long idVehicule);

    List<Vehicule> findByMarque(String marque);

    List<Vehicule> findByMarqueContaining(String texte);

    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);

    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);

    @Query("SELECT new tn.esprit.autoloc.web.dto.VehiculeDto(v.marque, v.modele, v.immatriculation) FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
    List<VehiculeDto> getVehiculesDtoByAgence(@Param("idAgence") Long idAgence);

    @Query("SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);
}
