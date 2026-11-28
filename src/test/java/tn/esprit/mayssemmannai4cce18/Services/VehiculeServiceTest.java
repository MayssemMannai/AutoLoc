package tn.esprit.mayssemmannai4cce18.Services;

import org.junit.jupiter.api.Test;
import tn.esprit.mayssemmannai4cce18.Domain.CategorieVehicule;
import tn.esprit.mayssemmannai4cce18.Domain.Vehicule;
import tn.esprit.mayssemmannai4cce18.Services.Impls.VehiculeService;
import tn.esprit.mayssemmannai4cce18.Web.Dto.VehiculeDto;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class VehiculeServiceTest {

    @Test
    void toDtoMapsVehicleWithoutAgency() {
        Vehicule vehicle = Vehicule.builder()
                .immatriculation("123-TUN-456")
                .marque("Toyota")
                .modele("Yaris")
                .categorie(CategorieVehicule.CITADINE)
                .tarifJournalier(new BigDecimal("120.00"))
                .build();

        VehiculeDto dto = new VehiculeService(null, null, null).toDto(vehicle);

        assertEquals("123-TUN-456", dto.getImmatriculation());
        assertEquals("Toyota", dto.getMarque());
        assertEquals("Yaris", dto.getModele());
        assertEquals(CategorieVehicule.CITADINE, dto.getCategorie());
        assertEquals(new BigDecimal("120.00"), dto.getTarifJournalier());
        assertNull(dto.getNomAgence());
    }

    @Test
    void toDtoReturnsNullForMissingVehicle() {
        assertNull(new VehiculeService(null, null, null).toDto(null));
    }
}
