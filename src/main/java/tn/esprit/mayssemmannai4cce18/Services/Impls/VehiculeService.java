package tn.esprit.mayssemmannai4cce18.Services.Impls;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.mayssemmannai4cce18.Domain.Equipement;
import tn.esprit.mayssemmannai4cce18.Domain.Agence;
import tn.esprit.mayssemmannai4cce18.Domain.Vehicule;
import tn.esprit.mayssemmannai4cce18.Domain.CategorieVehicule;
import tn.esprit.mayssemmannai4cce18.Repositories.IAgenceRepository;
import tn.esprit.mayssemmannai4cce18.Repositories.IEquipementRepository;
import tn.esprit.mayssemmannai4cce18.Repositories.IVehiculeRepository;
import tn.esprit.mayssemmannai4cce18.Services.IVehiculeService;
import tn.esprit.mayssemmannai4cce18.Web.Dto.VehiculeDto;
import tn.esprit.mayssemmannai4cce18.Web.Dto.VehiculeRequestDto;
import tn.esprit.mayssemmannai4cce18.Web.Dto.VehiculeResponseDto;
import tn.esprit.mayssemmannai4cce18.Web.Mapper.VehiculeMapper;

import java.util.ArrayList;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Slf4j
@RequiredArgsConstructor
@Service
public class VehiculeService implements IVehiculeService {

    private final IVehiculeRepository vehiculeRepository;
    private final IAgenceRepository agenceRepository;
    private final IEquipementRepository equipementRepository;
    private final VehiculeMapper vehiculeMapper;

    @Override
    public VehiculeResponseDto createVehicule(VehiculeRequestDto request) {
        Vehicule saved = vehiculeRepository.save(vehiculeMapper.toEntity(request));
        return vehiculeMapper.toResponse(saved);
    }

    @Override
    public List<VehiculeResponseDto> getAllVehiculesDto() {
        return vehiculeRepository.findAll().stream()
                .map(vehiculeMapper::toResponse)
                .toList();
    }

    @Override
    public List<VehiculeResponseDto> getVehiculesByClientEmail(String email) {
        return vehiculeRepository.findVehiculesByClientEmail(email).stream()
                .map(vehiculeMapper::toResponse)
                .toList();
    }

    @Override
    public List<VehiculeResponseDto> getVehiculesByClientEmailUsingExists(String email) {
        return vehiculeRepository.findVehiculesByClientEmailUsingExists(email).stream()
                .map(vehiculeMapper::toResponse)
                .toList();
    }

    @Override
    public List<Vehicule> getVehiculesByCategorieAndPriceBetween(
            CategorieVehicule categorie,
            java.math.BigDecimal minPrice,
            java.math.BigDecimal maxPrice) {
        if (minPrice.compareTo(maxPrice) > 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Le montant minimal doit être inférieur ou égal au montant maximal"
            );
        }
        return vehiculeRepository.findByCategorieAndTarifJournalierBetween(categorie, minPrice, maxPrice);
    }

    @Override
    public List<Vehicule> getVehiculesByCategorie(CategorieVehicule categorie) {
        return vehiculeRepository.findByCategorie(categorie);
    }

    @Override
    public List<Vehicule> getVehiculesByCategorieAndAgenceNom(
            CategorieVehicule categorie,
            String nomAgence) {
        return vehiculeRepository.findByCategorieAndAgenceNom(categorie, nomAgence);
    }

    @Override
    public List<Vehicule> getVehiculesByCategorieAndAgenceNomUsingPath(
            CategorieVehicule categorie, String nomAgence) {
        return vehiculeRepository.findByCategorieAndAgenceNomUsingPath(categorie, nomAgence);
    }

    @Override
    public Vehicule createVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }
    //lehnaaaaaaaa
    @Override
    public VehiculeDto getVehiculeDtoById(Long id) {
        Vehicule vehicule = vehiculeRepository.findById(id).orElse(null);
        return toDto(vehicule);
    }
    @Override
    public Vehicule getVehiculeById(Long id) {
        return vehiculeRepository.findById(id).orElse(null);
    }
    @Override
    public Vehicule updateVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public void deleteVehicule(Long id) {
        vehiculeRepository.deleteById(id);
    }

    @Override
    public List<Vehicule> getAllVehicules() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule assignVehiculeToAgence(Long idVehicule, long idAgence){
        Vehicule vehicule = getRequiredVehicule(idVehicule);
        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Agence introuvable : " + idAgence));
        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule assignVehiculeToEquipement(Long idVehicule, Long idEquipement){
        Vehicule vehicule = getRequiredVehicule(idVehicule);
        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Équipement introuvable : " + idEquipement));

        if (!vehicule.getEquipements().contains(equipement)) {
            vehicule.getEquipements().add(equipement);
        }
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule desaffecterVehiculeDeEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = getRequiredVehicule(idVehicule);

        if (vehicule.getEquipements() != null) {
            vehicule.getEquipements().removeIf(equipement ->
                    equipement != null && equipement.getIdEquipement().equals(idEquipement));
        }

        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule desaffecterVehiculeDeAgence(Long idVehicule) {
        Vehicule vehicule = getRequiredVehicule(idVehicule);
        vehicule.setAgence(null);
        return vehiculeRepository.save(vehicule);
    }
    public Vehicule addVehiculeAndAssignAgece(Vehicule vehicule, Long idAgence){
        Agence agence = agenceRepository.findById(idAgence).orElseThrow(() -> new RuntimeException("Agence not found with id: " + idAgence));
        if (agence != null) {
            vehicule.setAgence(agence);
        }
        return vehiculeRepository.save(vehicule);
    }

    @Override

    public Vehicule addVehiculeWithEquipementAndAssignAgence(Vehicule vehicule, Long idAgence, Long idEquipement) {
        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new RuntimeException("Agence not found with id: " + idAgence));
        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new RuntimeException("Equipement not found with id: " + idEquipement));

        vehicule.setAgence(agence);
        vehicule.setEquipements(new ArrayList<>(List.of(equipement)));
        return vehiculeRepository.save(vehicule);
    }
  //zedetha wa7adha exemple reponse najem n7oth fi methode get id vehicule lfou9
    @Override
    public VehiculeDto toDto(Vehicule vehicule) {
        return vehiculeMapper.toDto(vehicule);
    }

    private Vehicule getRequiredVehicule(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Véhicule introuvable : " + id));
    }

    @Scheduled(cron ="*/15 * * * * ?")
    @Override
    public void alert() {
      log.info("alert");
    }
}




