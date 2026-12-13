package tn.esprit.mayssemmannai4cce18.Web.Mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.mayssemmannai4cce18.Domain.Vehicule;
import tn.esprit.mayssemmannai4cce18.Web.Dto.VehiculeDto;
import tn.esprit.mayssemmannai4cce18.Web.Dto.VehiculeRequestDto;
import tn.esprit.mayssemmannai4cce18.Web.Dto.VehiculeResponseDto;

@Mapper(componentModel = "spring")
public interface VehiculeMapper {

    @Mapping(target = "idVehicule", ignore = true)
    @Mapping(target = "statut", ignore = true)
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "maintenances", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    Vehicule toEntity(VehiculeRequestDto request);
//ena wa7di zedet mapper wa7dou
    @Mapping(source = "idVehicule", target = "id")
    @Mapping(source = "immatriculation", target = "immatriculation")
    @Mapping(source = "marque", target = "marque")
    @Mapping(source = "modele", target = "modele")
    @Mapping(source = "categorie", target = "categorie")
    @Mapping(source = "tarifJournalier", target = "tarifJournalier")
    @Mapping(source = "agence.nom", target = "nomAgence")
    VehiculeDto toDto(Vehicule vehicule);

    @Mapping(source = "idVehicule", target = "id")
    @Mapping(source = "immatriculation", target = "immatriculation")
    @Mapping(source = "marque", target = "marque")
    @Mapping(source = "modele", target = "modele")
    @Mapping(source = "categorie", target = "categorie")
    @Mapping(source = "tarifJournalier", target = "tarifJournalier")
    @Mapping(source = "agence.nom", target = "nomAgence")
    VehiculeResponseDto toResponse(Vehicule vehicule);
}
