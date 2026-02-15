package ma.fsr.ms.dossierservice.dto;

import lombok.Data;

import java.time.LocalDate;
@Data
public class PatientDto {
    private Long id;
    private String nom;
    private String genre;
    private LocalDate dateNaissance;
    private String telephone;
}
