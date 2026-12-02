package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IContratRepository;
import tn.esprit.autoloc.repository.IReservationRepository;
import tn.esprit.autoloc.web.dto.ContratDTO;
import tn.esprit.autoloc.web.dto.PaiementDTO;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ContratServiceImpl implements IContratService {

    private final IContratRepository contratRepository;
    private final IReservationRepository reservationRepository;

    private PaiementDTO paiementToDTO(Paiement p) {
        PaiementDTO dto = new PaiementDTO();
        dto.setIdPaiement(p.getIdPaiement());
        dto.setMontant(p.getMontant());
        dto.setDatePaiement(p.getDatePaiement());
        dto.setModePaiement(p.getModePaiement());
        return dto;
    }

    private Paiement paiementToEntity(PaiementDTO dto, Contrat contrat) {
        Paiement p = new Paiement();
        p.setMontant(dto.getMontant());
        p.setDatePaiement(dto.getDatePaiement());
        p.setModePaiement(dto.getModePaiement());
        p.setContrat(contrat);
        return p;
    }

    private Contrat toEntity(ContratDTO dto) {
        Contrat c = new Contrat();
        c.setDateSignature(dto.getDateSignature());
        c.setMontantTotal(dto.getMontantTotal());
        c.setValide(dto.getValide());
        if (dto.getIdReservation() != null) {
            Reservation r = reservationRepository.findById(dto.getIdReservation())
                    .orElseThrow(() -> new ResourceNotFoundException("Reservation", dto.getIdReservation()));
            c.setReservation(r);
        }
        if (dto.getPaiements() != null) {
            for (PaiementDTO pDto : dto.getPaiements()) {
                c.getPaiements().add(paiementToEntity(pDto, c));
            }
        }
        return c;
    }

    private ContratDTO toDTO(Contrat c) {
        ContratDTO dto = new ContratDTO();
        dto.setIdContrat(c.getIdContrat());
        dto.setDateSignature(c.getDateSignature());
        dto.setMontantTotal(c.getMontantTotal());
        dto.setValide(c.getValide());
        if (c.getReservation() != null) {
            dto.setIdReservation(c.getReservation().getIdReservation());
        }
        dto.setPaiements(c.getPaiements().stream()
                .map(this::paiementToDTO)
                .collect(Collectors.toList()));
        return dto;
    }

    @Override
    public ContratDTO create(ContratDTO dto) {
        if (dto.getIdContrat() != null) {
            throw new IllegalArgumentException("Un nouveau contrat ne doit pas avoir d'identifiant");
        }
        return toDTO(contratRepository.save(toEntity(dto)));
    }

    @Override
    public ContratDTO findById(Long id) {
        return toDTO(contratRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat", id)));
    }

    @Override
    public List<ContratDTO> findAll() {
        return contratRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public ContratDTO update(Long id, ContratDTO dto) {
        Contrat existant = contratRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat", id));
        existant.setDateSignature(dto.getDateSignature());
        existant.setMontantTotal(dto.getMontantTotal());
        existant.setValide(dto.getValide());
        if (dto.getIdReservation() != null) {
            Reservation r = reservationRepository.findById(dto.getIdReservation())
                    .orElseThrow(() -> new ResourceNotFoundException("Reservation", dto.getIdReservation()));
            existant.setReservation(r);
        }
        // paiements non touchés (cascade + orphanRemoval sont gérés par l'entité)
        return toDTO(contratRepository.save(existant));
    }

    @Override
    public void deleteById(Long id) {
        if (!contratRepository.existsById(id)) {
            throw new ResourceNotFoundException("Contrat", id);
        }
        contratRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ContratDTO> findContratsByVehiculeId(Long idVehicule) {
        return contratRepository.findByReservationVehiculeIdVehicule(idVehicule)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ContratDTO> findContratsByReservationId(Long idReservation) {
        return contratRepository.findByReservationIdReservation(idReservation)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }
}