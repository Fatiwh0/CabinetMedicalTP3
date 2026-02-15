package ma.fsr.ms.consultationservice.service;

import ma.fsr.ms.consultationservice.client.RendezVousClient;
import ma.fsr.ms.consultationservice.client.dto.RendezVousResponse;
import ma.fsr.ms.consultationservice.exception.InvalidConsultationDateException;
import ma.fsr.ms.consultationservice.exception.InvalidRapportException;
import ma.fsr.ms.consultationservice.model.Consultation;
import ma.fsr.ms.consultationservice.repository.ConsultationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConsultationService {
    private final ConsultationRepository consultationRepository;
    private final RendezVousClient rendezVousClient;
    public ConsultationService(ConsultationRepository consultationRepository, RendezVousClient rendezVousClient){
        this.consultationRepository = consultationRepository;
        this.rendezVousClient = rendezVousClient;
    }
    public Consultation create(Consultation consultation){
        rendezVousClient.verifierRendezVous(consultation.getIdRendezVous());
        RendezVousResponse rdv = rendezVousClient.getRendezVousById(consultation.getIdRendezVous());

        if(consultation.getDateConsultation() == null )
            throw new InvalidConsultationDateException("La date de consultation est obligatoire !!");
        if(consultation.getDateConsultation().isBefore(rdv.getDateRDV()))
            throw new InvalidConsultationDateException("Date de consultation invalide.");
        if(consultation.getRapport() != null && consultation.getRapport().length() < 10)
            throw new InvalidRapportException();

        return consultationRepository.save(consultation);
    }
    public Consultation getById(Long idConsultation){
        return consultationRepository.findById(idConsultation).orElseThrow(()->new RuntimeException("Consultation introuvable : id = "+idConsultation));
    }
    public List<Consultation> list(){
        return consultationRepository.findAll();
    }
    public List<Consultation> getRendezVousById(Long idRendezVous){
        return consultationRepository.findByIdRendezVous(idRendezVous);
    }
    public Consultation modifierConsultation(Long idConsultation, Consultation NewConsultation){
        Consultation consultation = consultationRepository.findById(idConsultation).orElseThrow(()-> new RuntimeException("Consultation introuvable !!"));
        consultation.setDateConsultation(NewConsultation.getDateConsultation());
        consultation.setRapport(NewConsultation.getRapport());
        consultation.setIdRendezVous(NewConsultation.getIdRendezVous());
        return consultationRepository.save(consultation);
    }
    public void delete(Long idConsultation){
     Consultation consultation = consultationRepository.findById(idConsultation).orElseThrow(()-> new RuntimeException("Consultation introuvable !!"));
    consultationRepository.delete(consultation);
    }


}
