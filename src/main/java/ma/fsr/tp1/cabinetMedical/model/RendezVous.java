package ma.fsr.tp1.cabinetMedical.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor
public class RendezVous {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate dateRdv;
    private String statut;

    @ManyToOne
    private Patient patient;

    @ManyToOne
    private Medecin medecin;
}