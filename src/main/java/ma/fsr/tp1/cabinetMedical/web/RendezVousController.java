package ma.fsr.tp1.cabinetMedical.web;

import java.util.List;
import lombok.RequiredArgsConstructor;
import ma.fsr.tp1.cabinetMedical.model.RendezVous;
import ma.fsr.tp1.cabinetMedical.service.RendezVousService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rendezvous")
@RequiredArgsConstructor
public class RendezVousController {
    private final RendezVousService rendezVousService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RendezVous creer(@RequestParam Long patientId,
                            @RequestParam Long medecinId,
                            @RequestBody RendezVous rdv) {
        return rendezVousService.creer(patientId, medecinId, rdv);
    }

    @GetMapping
    public List<RendezVous> lister() {
        return rendezVousService.lister();
    }
}