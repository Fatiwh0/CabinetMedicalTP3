package ma.fsr.ms.dossierservice.dto;

import lombok.Data;

import java.util.List;
@Data
public class DossierPatientDto {
    private PatientDto patient;
    private List<RendezVousDto> rendezVous;
    private List<ConsultationDto> consultations;
}
