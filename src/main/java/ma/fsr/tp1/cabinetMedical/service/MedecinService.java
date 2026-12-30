package ma.fsr.tp1.cabinetMedical.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import ma.fsr.tp1.cabinetMedical.model.Medecin;
import ma.fsr.tp1.cabinetMedical.repository.MedecinRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MedecinService {
    private final MedecinRepository medecinRepository;

    public Medecin creer(Medecin medecin) {
        medecin.setId(null);
        return medecinRepository.save(medecin);
    }

    public List<Medecin> lister() {
        return medecinRepository.findAll();
    }
}
