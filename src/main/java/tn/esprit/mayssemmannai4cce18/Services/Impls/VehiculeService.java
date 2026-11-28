package tn.esprit.mayssemmannai4cce18.Services.Impls;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.mayssemmannai4cce18.Domain.Equipement;
import tn.esprit.mayssemmannai4cce18.Domain.Agence;
import tn.esprit.mayssemmannai4cce18.Domain.Vehicule;
import tn.esprit.mayssemmannai4cce18.Repositories.IAgenceRepository;
import tn.esprit.mayssemmannai4cce18.Repositories.IEquipementRepository;
import tn.esprit.mayssemmannai4cce18.Repositories.IVehiculeRepository;
import tn.esprit.mayssemmannai4cce18.Services.IVehiculeService;
import tn.esprit.mayssemmannai4cce18.Web.Dto.VehiculeDto;

import java.util.ArrayList;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@RequiredArgsConstructor
@Service
public class VehiculeService implements IVehiculeService {

    private final IVehiculeRepository vehiculeRepository;
    private final IAgenceRepository agenceRepository;
    private final IEquipementRepository equipementRepository;

    @Override
    public Vehicule createVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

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

    @Override
    public VehiculeDto toDto(Vehicule vehicule) {
        if (vehicule == null) {
            return null;
        }
        VehiculeDto vehiculeDto = new VehiculeDto();
        vehiculeDto.setImmatriculation(vehicule.getImmatriculation());
        vehiculeDto.setMarque(vehicule.getMarque());
        vehiculeDto.setModele(vehicule.getModele());
        vehiculeDto.setCategorie(vehicule.getCategorie());
        vehiculeDto.setTarifJournalier(vehicule.getTarifJournalier());
        vehiculeDto.setNomAgence(vehicule.getAgence() == null ? null : vehicule.getAgence().getNom());
        return vehiculeDto;
    }

    private Vehicule getRequiredVehicule(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Véhicule introuvable : " + id));
    }


}
