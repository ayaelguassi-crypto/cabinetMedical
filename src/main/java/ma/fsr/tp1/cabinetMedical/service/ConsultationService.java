package ma.fsr.tp1.cabinetMedical.service;

import lombok.RequiredArgsConstructor;
import ma.fsr.tp1.cabinetMedical.model.*;
import ma.fsr.tp1.cabinetMedical.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class ConsultationService {
    private final ConsultationRepository consultationRepository;
    private final RendezVousRepository rendezVousRepository;

    @Transactional
    public Consultation creer(Long rendezVousId, Consultation consultation) {
        RendezVous rdv = rendezVousRepository.findById(rendezVousId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Rendez-vous introuvable"));
        if ("TERMINE".equals(rdv.getStatut())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Consultation déjà enregistrée");
        }

        rdv.setStatut("TERMINE");
        consultation.setId(null);
        consultation.setRendezVous(rdv);
        return consultationRepository.save(consultation);
    }
}