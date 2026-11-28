package tn.esprit.mayssemmannai4cce18.Services;

import tn.esprit.mayssemmannai4cce18.Domain.Vehicule;
import tn.esprit.mayssemmannai4cce18.Web.Dto.VehiculeDto;

import java.util.List;

public interface IVehiculeService {
    Vehicule createVehicule(Vehicule vehicule);
    VehiculeDto toDto(Vehicule vehicule);
    Vehicule getVehiculeById(Long id);
    VehiculeDto getVehiculeDtoById(Long id);
    Vehicule updateVehicule(Vehicule vehicule);
    void deleteVehicule(Long id);
    List<Vehicule> getAllVehicules();
    Vehicule assignVehiculeToAgence(Long idVehicule, long idAgence);
    Vehicule desaffecterVehiculeDeAgence(Long idVehicule);
    Vehicule assignVehiculeToEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterVehiculeDeEquipement(Long idVehicule, Long idEquipement);
    Vehicule  addVehiculeAndAssignAgece(Vehicule vehicule, Long idAgenece);
    Vehicule addVehiculeWithEquipementAndAssignAgence(Vehicule vehicule, Long idAgence, Long idEquipement);
}
