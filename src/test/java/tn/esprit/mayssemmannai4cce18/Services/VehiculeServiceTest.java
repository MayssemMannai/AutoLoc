package tn.esprit.mayssemmannai4cce18.Services;

import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import tn.esprit.mayssemmannai4cce18.Domain.Agence;
import tn.esprit.mayssemmannai4cce18.Domain.CategorieVehicule;
import tn.esprit.mayssemmannai4cce18.Domain.Vehicule;
import tn.esprit.mayssemmannai4cce18.Services.Impls.VehiculeService;
import tn.esprit.mayssemmannai4cce18.Web.Dto.VehiculeDto;
import tn.esprit.mayssemmannai4cce18.Web.Mapper.VehiculeMapper;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class VehiculeServiceTest {

    private final VehiculeMapper mapper = Mappers.getMapper(VehiculeMapper.class);

    @Test
    void toDtoMapsAllVehicleAttributes() {
        Agence agence = Agence.builder()
                .nom("Agence Centre")
                .build();

        Vehicule vehicle = Vehicule.builder()
                .idVehicule(42L)
                .immatriculation("123-TUN-456")
                .marque("Toyota")
                .modele("Yaris")
                .categorie(CategorieVehicule.CITADINE)
                .tarifJournalier(new BigDecimal("120.00"))
                .agence(agence)
                .build();

        VehiculeDto dto = new VehiculeService(null, null, null, mapper).toDto(vehicle);

        assertEquals(42L, dto.getId());
        assertEquals("123-TUN-456", dto.getImmatriculation());
        assertEquals("Toyota", dto.getMarque());
        assertEquals("Yaris", dto.getModele());
        assertEquals(CategorieVehicule.CITADINE, dto.getCategorie());
        assertEquals(new BigDecimal("120.00"), dto.getTarifJournalier());
        assertEquals("Agence Centre", dto.getNomAgence());
    }

    @Test
    void toDtoReturnsNullForMissingVehicle() {
        assertNull(new VehiculeService(null, null, null, mapper).toDto(null));
    }
}
