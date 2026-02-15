package ma.fsr.ms.consultationservice.web;

import ma.fsr.ms.consultationservice.model.Consultation;
import ma.fsr.ms.consultationservice.service.ConsultationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/internal/api/v1/consultations ")
public class ConsultationController {
    private final ConsultationService consultationService;
    public  ConsultationController(ConsultationService consultationService){
        this.consultationService = consultationService;
    }
    @PostMapping
    public Consultation creerConsultation(@RequestBody Consultation consultation){
        return consultationService.create(consultation);
    }
    @GetMapping
    public List<Consultation> list(){
        return consultationService.list();
    }
    @GetMapping("/{idConsultation}")
    public Consultation getById(@PathVariable Long idConsultation){
        return consultationService.getById(idConsultation);
    }
    @GetMapping("/rendezvous/{idRendezVous}")
    public List<Consultation> findIdRendezVousBy(@PathVariable Long idRendezVous){
        return consultationService.getRendezVousById(idRendezVous);
    }
    @PutMapping("/{idConsultation}")
    public Consultation modifier(@PathVariable Long idConsultation, @RequestBody Consultation NewConsultation){
        return consultationService.modifierConsultation(idConsultation,NewConsultation);
    }
    @DeleteMapping("/{idConsultation}")
    public void delete(@PathVariable Long idConsultation){
        consultationService.delete(idConsultation);
    }
}
