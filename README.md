# TP1 : Application monolithique, Cabinet Médical

## Technologies
Java 21, Spring Boot 4.2.1, Spring Web, Spring Data JPA, H2, Lombok

## Architecture
- `model` : entités Patient, Medecin, RendezVous, Consultation
- `repository` : accès aux données
- `service` : logique métier
- `web` : contrôleurs REST

## Lancement
    ./mvnw spring-boot:run

Console H2 : http://localhost:8080/h2-console (JDBC URL `jdbc:h2:mem:cabinetMedicalTp1DB`, utilisateur `sa`)

## Endpoints REST
| Méthode | URL | Description |
|---|---|---|
| GET | /api/patients | Lister les patients |
| POST | /api/patients | Créer un patient |
| GET | /api/medecins | Lister les médecins |
| POST | /api/medecins | Créer un médecin |
| GET | /api/rendezvous | Lister les rendez-vous |
| POST | /api/rendezvous?patientId=1&medecinId=1 | Créer un rendez-vous |
| POST | /api/consultations?rendezVousId=1 | Enregistrer une consultation |

## Tests
Les tests des endpoints REST ont été réalisés avec l'extension REST Client de VS Code (voir `requests.http`).
Les captures des tests se trouvent dans le dossier [captures](captures/).