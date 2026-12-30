package ma.fsr.tp1.cabinetMedical.web;

import java.util.List;
import lombok.RequiredArgsConstructor;
import ma.fsr.tp1.cabinetMedical.model.Medecin;
import ma.fsr.tp1.cabinetMedical.service.MedecinService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/medecins")
@RequiredArgsConstructor
public class MedecinController {
    private final MedecinService medecinService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Medecin creer(@RequestBody Medecin medecin) {
        return medecinService.creer(medecin);
    }

    @GetMapping
    public List<Medecin> lister() {
        return medecinService.lister();
    }
}