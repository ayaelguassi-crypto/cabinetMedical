package ma.fsr.tp1.cabinetMedical.web;

import java.util.List;
import lombok.RequiredArgsConstructor;
import ma.fsr.tp1.cabinetMedical.model.Patient;
import ma.fsr.tp1.cabinetMedical.service.PatientService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
public class PatientController {
    private final PatientService patientService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Patient creer(@RequestBody Patient patient) {
        return patientService.creer(patient);
    }

    @GetMapping
    public List<Patient> lister() {
        return patientService.lister();
    }
}