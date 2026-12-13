package tn.esprit.mayssemmannai4cce18.Services.Impls;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.mayssemmannai4cce18.Domain.Reservation;
import tn.esprit.mayssemmannai4cce18.Repositories.IReservationRepository;
import tn.esprit.mayssemmannai4cce18.Repositories.IClientRepository;
import tn.esprit.mayssemmannai4cce18.Repositories.IVehiculeRepository;
import tn.esprit.mayssemmannai4cce18.Services.IReservationService;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ReservationServiceImpl implements IReservationService {

    private final IReservationRepository reservationRepository;
    private final IClientRepository clientRepository;
    private final IVehiculeRepository vehiculeRepository;

    @Override
    public Reservation createReservation(Reservation reservation) {
        if (reservation.getClient() == null || reservation.getClient().getIdClient() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Le client est obligatoire");
        }
        if (reservation.getVehicule() == null || reservation.getVehicule().getIdVehicule() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Le véhicule est obligatoire");
        }

        reservation.setClient(clientRepository.findById(reservation.getClient().getIdClient())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Client introuvable : " + reservation.getClient().getIdClient())));
        reservation.setVehicule(vehiculeRepository.findById(reservation.getVehicule().getIdVehicule())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Véhicule introuvable : " + reservation.getVehicule().getIdVehicule())));
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation getReservationById(Long id) {
        return reservationRepository.findById(id).orElse(null);
    }

    @Override
    public Reservation updateReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public void deleteReservation(Long id) {
        reservationRepository.deleteById(id);
    }

    @Override
    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }
}
