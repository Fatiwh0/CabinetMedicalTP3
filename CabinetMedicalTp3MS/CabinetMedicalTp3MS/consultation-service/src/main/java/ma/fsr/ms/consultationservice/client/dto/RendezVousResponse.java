package ma.fsr.ms.consultationservice.client.dto;

import java.time.LocalDate;

public class RendezVousResponse {
    private Long id;
    private LocalDate dateRDV;
    private String statut;
    private Long patientId;
    private Long medecinId;
    public void setId(Long id){
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setDateRDV(LocalDate dateRDV) {
        this.dateRDV = dateRDV;
    }

    public LocalDate getDateRDV() {
        return dateRDV;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getStatut() {
        return statut;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public Long getPatientId() {
        return patientId;
    }

    public void setMedecinId(Long medecinId) {
        this.medecinId = medecinId;
    }

    public Long getMedecinId() {
        return medecinId;
    }
}
