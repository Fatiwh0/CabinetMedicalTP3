package ma.fsr.ms.dossierservice.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class RendezVousDto {
    private Long id;
    private LocalDate dateRDV;
    private Long idPatient;
    private Long idMedecin;
    private StatutRdvDto statut;
}
