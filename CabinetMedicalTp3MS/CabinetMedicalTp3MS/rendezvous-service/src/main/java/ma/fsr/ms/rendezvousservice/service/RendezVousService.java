package ma.fsr.ms.rendezvousservice.service;

import ma.fsr.ms.rendezvousservice.client.MedecinClient;
import ma.fsr.ms.rendezvousservice.client.PatientClient;
import ma.fsr.ms.rendezvousservice.model.RendezVous;
import ma.fsr.ms.rendezvousservice.model.StatutRdv;
import ma.fsr.ms.rendezvousservice.repository.RendezVousRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class RendezVousService {
    private final RendezVousRepository rendezVousRepository;
    private final PatientClient patientClient;
    private final MedecinClient medecinClient;
    public RendezVousService(RendezVousRepository rendezVousRepository, PatientClient patientClient, MedecinClient medecinClient){
        this.rendezVousRepository = rendezVousRepository;
        this.patientClient = patientClient;
        this.medecinClient = medecinClient;
    }
    public RendezVous create(RendezVous rendezVous){
        if(rendezVous.getDateRDV().isBefore(LocalDate.now()))
            throw new RuntimeException("La date du rendez-vous doit être future.");
        if(rendezVous.getPatientId() == null)
            throw new RuntimeException("Patient introuvable !!");
        if(rendezVous.getMedecinId() == null)
            throw new RuntimeException("Médecin introuvable !!");
        if(!rendezVous.getStatut().equals("PLANIFIE") || !rendezVous.getStatut().equals("ANNULE") || !rendezVous.getStatut().equals("TERMINE"))
            throw new RuntimeException("Statut invalide. Valeurs possibles : PLANIFIE, ANNULE, TERMINE");
        return rendezVousRepository.save(rendezVous);
    }
    public RendezVous getById(Long idRendezVous){
        return rendezVousRepository.findById(idRendezVous).orElseThrow(()-> new RuntimeException("RendezVous introuvable : id = "+idRendezVous));
    }
    public List<RendezVous> findPatientById(Long idPatient){
patientClient.verifierPatient(idPatient);
return rendezVousRepository.findByPatientId(idPatient);
    }
    public  List<RendezVous> findMedecinById(Long idMedecin){
        medecinClient.verifierMedecin(idMedecin);
        return rendezVousRepository.findByMedecinId(idMedecin);
    }
    public List<RendezVous> list(){
        return rendezVousRepository.findAll();
    }
    public RendezVous modifierRendezVous(Long idRendezVous, RendezVous NewRendezVous){
        RendezVous rendezVous = rendezVousRepository.findById(idRendezVous).orElseThrow(()-> new RuntimeException("Rendez-vous introuvable : id = "+idRendezVous));
        rendezVous.setStatut(NewRendezVous.getStatut());
        rendezVous.setDateRDV(NewRendezVous.getDateRDV());
        rendezVous.setMedecinId(NewRendezVous.getMedecinId());
        rendezVous.setPatientId(NewRendezVous.getPatientId());
        return rendezVousRepository.save(rendezVous);
    }
    public RendezVous changerStatutRDV(Long idRendezVous, StatutRdv statut){
RendezVous rendezVous = rendezVousRepository.findById(idRendezVous).orElseThrow(()-> new RuntimeException("Rendez vous introuvable : id = "+idRendezVous));
rendezVous.setStatut(statut);
return rendezVousRepository.save(rendezVous);
    }
    public void delete(Long idRendezVous){
        RendezVous rendezVous = rendezVousRepository.findById(idRendezVous).orElseThrow(()-> new RuntimeException("Rendez-vous introuvable : id = "+idRendezVous));
     rendezVousRepository.delete(rendezVous);
    }
}
