package ma.fsr.tp1.cabinetMedical.web;

import lombok.RequiredArgsConstructor;
import ma.fsr.tp1.cabinetMedical.model.Consultation;
import ma.fsr.tp1.cabinetMedical.service.ConsultationService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/consultations")
@RequiredArgsConstructor
public class ConsultationController {
    private final ConsultationService consultationService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Consultation creer(@RequestParam Long rendezVousId,  @RequestBody Consultation consultation) {
        return consultationService.creer(rendezVousId, consultation);
    }
}
