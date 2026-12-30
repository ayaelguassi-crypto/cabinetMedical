package ma.fsr.tp1.cabinetMedical.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
@Entity
@Data @NoArgsConstructor @AllArgsConstructor

public class Patient {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private LocalDate dateNaissance;
    private String genre;
    private String telephone;
}
