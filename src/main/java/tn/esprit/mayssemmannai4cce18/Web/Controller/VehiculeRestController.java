package tn.esprit.mayssemmannai4cce18.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;
import tn.esprit.mayssemmannai4cce18.Services.Impls.VehiculeService;
import tn.esprit.mayssemmannai4cce18.Domain.Vehicule;
import tn.esprit.mayssemmannai4cce18.Domain.CategorieVehicule;
import lombok.RequiredArgsConstructor;
import tn.esprit.mayssemmannai4cce18.Web.Dto.VehiculeDto;
import tn.esprit.mayssemmannai4cce18.Web.Dto.VehiculeRequestDto;
import tn.esprit.mayssemmannai4cce18.Web.Dto.VehiculeResponseDto;
import jakarta.validation.Valid;
import java.math.BigDecimal;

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

    @PostMapping("/dto")
    public VehiculeResponseDto addVehiculeWithDto(@Valid @RequestBody VehiculeRequestDto request) {
        return vehiculeService.createVehicule(request);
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

    @GetMapping("/dto")
    public List<VehiculeResponseDto> getAllVehiculesDto() {
        return vehiculeService.getAllVehiculesDto();
    }

    @GetMapping("/by-client-email")
    @Operation(summary = "Afficher les véhicules réservés par email client")
    public List<VehiculeResponseDto> getVehiculesByClientEmail(
            @RequestParam String email) {
        return vehiculeService.getVehiculesByClientEmail(email);
    }

    @GetMapping("/by-client-email-exists")
    @Operation(summary = "Véhicules réservés par email, écriture JPQL EXISTS")
    public List<VehiculeResponseDto> getVehiculesByClientEmailUsingExists(
            @RequestParam String email) {
        return vehiculeService.getVehiculesByClientEmailUsingExists(email);
    }

    @GetMapping("/filter")
    public List<Vehicule> getVehiculesByCategorieAndPriceBetween(
            @RequestParam CategorieVehicule categorie,
            @RequestParam BigDecimal minPrice,
            @RequestParam BigDecimal maxPrice) {
        return vehiculeService.getVehiculesByCategorieAndPriceBetween(categorie, minPrice, maxPrice);
    }

    @GetMapping("/by-categorie")
    public List<Vehicule> getVehiculesByCategorie(
            @RequestParam CategorieVehicule categorie) {
        return vehiculeService.getVehiculesByCategorie(categorie);
    }

    @GetMapping("/by-categorie-agence")
    public List<Vehicule> getVehiculesByCategorieAndAgenceNom(
            @RequestParam CategorieVehicule categorie,
            @RequestParam String nomAgence) {
        return vehiculeService.getVehiculesByCategorieAndAgenceNom(categorie, nomAgence);
    }

    @GetMapping("/by-categorie-agence-path")
    @Operation(summary = "Véhicules par catégorie et agence, navigation JPQL")
    public List<Vehicule> getVehiculesByCategorieAndAgenceNomUsingPath(
            @RequestParam CategorieVehicule categorie,
            @RequestParam String nomAgence) {
        return vehiculeService.getVehiculesByCategorieAndAgenceNomUsingPath(categorie, nomAgence);
    }


}
