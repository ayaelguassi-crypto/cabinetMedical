package ma.fsr.tp1.cabinetMedical.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import ma.fsr.tp1.cabinetMedical.model.Patient;
import ma.fsr.tp1.cabinetMedical.repository.PatientRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientService {
    private final PatientRepository patientRepository;

    public Patient creer(Patient patient) {
        patient.setId(null);
        return patientRepository.save(patient);
    }

    public List<Patient> lister() {
        return patientRepository.findAll();
    }
}