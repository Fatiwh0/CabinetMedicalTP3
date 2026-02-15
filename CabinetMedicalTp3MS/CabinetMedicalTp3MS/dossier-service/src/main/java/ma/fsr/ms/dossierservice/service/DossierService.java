package ma.fsr.ms.dossierservice.service;

import ma.fsr.ms.dossierservice.client.ConsultationClient;
import ma.fsr.ms.dossierservice.client.PatientClient;
import ma.fsr.ms.dossierservice.client.RendezVousClient;
import ma.fsr.ms.dossierservice.dto.ConsultationDto;
import ma.fsr.ms.dossierservice.dto.DossierPatientDto;
import ma.fsr.ms.dossierservice.dto.PatientDto;
import ma.fsr.ms.dossierservice.dto.RendezVousDto;
import ma.fsr.ms.dossierservice.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DossierService {
    private final PatientClient patientClient;
    private final ConsultationClient consultationClient;
    private final RendezVousClient rendezVousClient;

    public DossierService(PatientClient patientClient, ConsultationClient consultationClient, RendezVousClient rendezVousClient) {
        this.patientClient = patientClient;
        this.consultationClient = consultationClient;
        this.rendezVousClient = rendezVousClient;
    }

    public DossierPatientDto getDossierPatient(Long idPatient) {
        PatientDto patient = patientClient.getPatientById(idPatient);
        if (patient == null) {
            throw new ResourceNotFoundException("Patient introuvable avec l'id: " + idPatient);
        }
        List<RendezVousDto> rendezvous = rendezVousClient.getRendezVousById(idPatient);
        List<ConsultationDto> consultations = consultationClient.getConsultationById(idPatient);
        DossierPatientDto dossier = new DossierPatientDto();
        dossier.setPatient(patient);
        dossier.setRendezVous(rendezvous);
        dossier.setConsultations(consultations);
        return dossier;
    }
}