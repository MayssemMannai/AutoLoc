package tn.esprit.mayssemmannai4cce18.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;
import tn.esprit.mayssemmannai4cce18.Services.Impls.VehiculeService;
import tn.esprit.mayssemmannai4cce18.Domain.Vehicule;
import lombok.RequiredArgsConstructor;
import tn.esprit.mayssemmannai4cce18.Web.Dto.VehiculeDto;

import java.util.List;
@Tag(name="Vehicules", description="Ressource Vehicules")

@RequestMapping("/vehicules")
@RestController
@RequiredArgsConstructor
public class VehiculeRestController {
    private final VehiculeService vehiculeService;
    @Operation(summary = "Ajouter un véhicule", description = "Cette méthode permet d'ajouter un nouveau véhicule.")


    @PostMapping
    public Vehicule addVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.createVehicule(vehicule);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Rechercher un véhicule par identifiant")
    public Vehicule getVehiculeById(@PathVariable Long id) {
        return vehiculeService.getVehiculeById(id);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un véhicule")
    public Vehicule updateVehicule(@PathVariable Long id, @RequestBody Vehicule vehicule) {
        vehicule.setIdVehicule(id);
        return vehiculeService.updateVehicule(vehicule);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un véhicule par identifiant")
    public void deleteVehicule(@PathVariable Long id) {
        vehiculeService.deleteVehicule(id);
    }

    @GetMapping
    @Operation(summary = "Récupérer tous les véhicules")
    public List<Vehicule> getAllVehicules() {
        return vehiculeService.getAllVehicules();
    }

    @PutMapping("/{idVehicule}/agence/{idAgence}")
    public Vehicule assignVehiculeToAgence(@PathVariable Long idVehicule, @PathVariable long idAgence) {
        return vehiculeService.assignVehiculeToAgence(idVehicule, idAgence);
    }

    @PutMapping("/{idVehicule}/equipement/{idEquipement}")
    @Operation(summary = "Affecter un équipement à un véhicule")
    public Vehicule assignVehiculeToEquipement(
            @PathVariable Long idVehicule,
            @PathVariable long idEquipement) {
        return vehiculeService.assignVehiculeToEquipement(idVehicule, idEquipement);
    }

    @DeleteMapping("/{idVehicule}/equipement/{idEquipement}")
    @Operation(summary = "Désaffecter un équipement d'un véhicule")
    public Vehicule desaffecterVehiculeDeEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterVehiculeDeEquipement(idVehicule, idEquipement);
    }

    @DeleteMapping("/{idVehicule}/agence")
    @Operation(summary = "Désaffecter un véhicule de son agence")
    public Vehicule desaffecterVehiculeDeAgence(@PathVariable Long idVehicule) {
        return vehiculeService.desaffecterVehiculeDeAgence(idVehicule);
    }

    @PostMapping("/addVehiculeAndAssignAgece/{idAgence}")

    public Vehicule addVehiculeAndAssignAgece(@RequestBody Vehicule vehicule,@PathVariable Long idAgence){
        return vehiculeService. addVehiculeAndAssignAgece(vehicule, idAgence);



    }

    @PostMapping("/addVehiculeWithEquipementAndAssignAgence/{idAgence}/{idEquipement}")
    @Operation(summary = "Ajouter un véhicule et l'affecter à une agence et un équipement")
    public Vehicule addVehiculeWithEquipementAndAssignAgence(
            @RequestBody Vehicule vehicule,
            @PathVariable Long idAgence,
            @PathVariable Long idEquipement) {
        return vehiculeService.addVehiculeWithEquipementAndAssignAgence(vehicule, idAgence, idEquipement);
    }

    @GetMapping("/{id}/dto")
    public VehiculeDto getVehiculeDtoById(@PathVariable Long id) {
        return vehiculeService.getVehiculeDtoById(id);
    }


}
