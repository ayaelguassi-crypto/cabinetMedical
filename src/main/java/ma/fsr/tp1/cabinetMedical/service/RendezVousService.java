package ma.fsr.tp1.cabinetMedical.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import ma.fsr.tp1.cabinetMedical.model.*;
import ma.fsr.tp1.cabinetMedical.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class RendezVousService {
    private final RendezVousRepository rendezVousRepository;
    private final PatientRepository patientRepository;
    private final MedecinRepository medecinRepository;

    public RendezVous creer(Long patientId, Long medecinId, RendezVous rdv) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient introuvable"));
        Medecin medecin = medecinRepository.findById(medecinId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Médecin introuvable"));

        rdv.setId(null);
        rdv.setPatient(patient);
        rdv.setMedecin(medecin);
        rdv.setStatut("PLANIFIE");
        return rendezVousRepository.save(rdv);
    }

    public List<RendezVous> lister() {
        return rendezVousRepository.findAll();
    }
}
