package ma.fsr.tp1.cabinetMedical;

import java.time.LocalDate;
import ma.fsr.tp1.cabinetMedical.model.*;
import ma.fsr.tp1.cabinetMedical.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner init(PatientRepository patients, MedecinRepository medecins) {
        return args -> {
            patients.save(new Patient(null, "Ahmed Bennani", LocalDate.of(2000, 5, 12), "M", "0600000001"));
            patients.save(new Patient(null, "Sara Saiid", LocalDate.of(2001, 3, 20), "F", "0600000002"));
            medecins.save(new Medecin(null, "Dr. Mehdi", "Cardiologie", "mehdi@cabinet.ma"));
        };
    }
}