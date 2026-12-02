package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IClientRepository;
import tn.esprit.autoloc.repository.IReservationRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;
import tn.esprit.autoloc.web.dto.ReservationDTO;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ReservationServiceImpl implements IReservationService {

    private final IReservationRepository reservationRepository;
    private final IClientRepository clientRepository;
    private final IVehiculeRepository vehiculeRepository;

    private Client findClient(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client", id));
    }

    private Vehicule findVehicule(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", id));
    }

    private Reservation toEntity(ReservationDTO dto) {
        Reservation r = new Reservation();
        r.setDateDebut(dto.getDateDebut());
        r.setDateFin(dto.getDateFin());
        r.setStatut(dto.getStatut());
        r.setClient(findClient(dto.getIdClient()));
        r.setVehicule(findVehicule(dto.getIdVehicule()));
        return r;
    }

    private ReservationDTO toDTO(Reservation r) {
        ReservationDTO dto = new ReservationDTO();
        dto.setIdReservation(r.getIdReservation());
        dto.setDateDebut(r.getDateDebut());
        dto.setDateFin(r.getDateFin());
        dto.setStatut(r.getStatut());
        if (r.getClient() != null) dto.setIdClient(r.getClient().getIdClient());
        if (r.getVehicule() != null) dto.setIdVehicule(r.getVehicule().getIdVehicule());
        return dto;
    }

    @Override
    public ReservationDTO create(ReservationDTO dto) {
        if (dto.getIdReservation() != null) {
            throw new IllegalArgumentException("Une nouvelle réservation ne doit pas avoir d'identifiant");
        }
        if (dto.getDateFin().isBefore(dto.getDateDebut())) {
            throw new IllegalArgumentException("La date de fin ne peut pas être antérieure à la date de début");
        }
        return toDTO(reservationRepository.save(toEntity(dto)));
    }

    @Override
    public ReservationDTO findById(Long id) {
        return toDTO(reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", id)));
    }

    @Override
    public List<ReservationDTO> findAll() {
        return reservationRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public ReservationDTO update(Long id, ReservationDTO dto) {
        Reservation existant = reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", id));
        if (dto.getDateFin().isBefore(dto.getDateDebut())) {
            throw new IllegalArgumentException("La date de fin ne peut pas être antérieure à la date de début");
        }
        existant.setDateDebut(dto.getDateDebut());
        existant.setDateFin(dto.getDateFin());
        existant.setStatut(dto.getStatut());
        existant.setClient(findClient(dto.getIdClient()));
        existant.setVehicule(findVehicule(dto.getIdVehicule()));
        return toDTO(reservationRepository.save(existant));
    }

    @Override
    public void deleteById(Long id) {
        if (!reservationRepository.existsById(id)) {
            throw new ResourceNotFoundException("Reservation", id);
        }
        reservationRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationDTO> findReservationsByClientId(Long idClient) {
        return reservationRepository.findByClientIdClient(idClient)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationDTO> findReservationsByVehiculeId(Long idVehicule) {
        return reservationRepository.findByVehiculeIdVehicule(idVehicule)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }
}