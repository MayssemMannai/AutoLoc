package tn.esprit.mayssemmannai4cce18.Services;

import tn.esprit.mayssemmannai4cce18.Domain.Vehicule;
import tn.esprit.mayssemmannai4cce18.Domain.CategorieVehicule;
import tn.esprit.mayssemmannai4cce18.Web.Dto.VehiculeDto;
import tn.esprit.mayssemmannai4cce18.Web.Dto.VehiculeRequestDto;
import tn.esprit.mayssemmannai4cce18.Web.Dto.VehiculeResponseDto;

import java.util.List;
import java.math.BigDecimal;

public interface IVehiculeService {
    Vehicule createVehicule(Vehicule vehicule);
    VehiculeDto toDto(Vehicule vehicule);
    Vehicule getVehiculeById(Long id);
    VehiculeDto getVehiculeDtoById(Long id);
    VehiculeResponseDto createVehicule(VehiculeRequestDto request);
    List<VehiculeResponseDto> getAllVehiculesDto();
    List<VehiculeResponseDto> getVehiculesByClientEmail(String email);
    List<VehiculeResponseDto> getVehiculesByClientEmailUsingExists(String email);
    List<Vehicule> getVehiculesByCategorieAndPriceBetween(
            CategorieVehicule categorie,
            BigDecimal minPrice,
            BigDecimal maxPrice);
    List<Vehicule> getVehiculesByCategorie(CategorieVehicule categorie);
    List<Vehicule> getVehiculesByCategorieAndAgenceNom(
            CategorieVehicule categorie,
            String nomAgence);
    List<Vehicule> getVehiculesByCategorieAndAgenceNomUsingPath(
            CategorieVehicule categorie,
            String nomAgence);
    Vehicule updateVehicule(Vehicule vehicule);
    void deleteVehicule(Long id);
    List<Vehicule> getAllVehicules();
    Vehicule assignVehiculeToAgence(Long idVehicule, long idAgence);
    Vehicule desaffecterVehiculeDeAgence(Long idVehicule);
    Vehicule assignVehiculeToEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterVehiculeDeEquipement(Long idVehicule, Long idEquipement);
    Vehicule  addVehiculeAndAssignAgece(Vehicule vehicule, Long idAgenece);
    Vehicule addVehiculeWithEquipementAndAssignAgence(Vehicule vehicule, Long idAgence, Long idEquipement);
    void alert();
}
