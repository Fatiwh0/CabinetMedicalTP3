package ma.fsr.ms.rendezvousservice.web;

import ma.fsr.ms.rendezvousservice.model.RendezVous;
import ma.fsr.ms.rendezvousservice.model.StatutRdv;
import ma.fsr.ms.rendezvousservice.service.RendezVousService;
import ma.fsr.ms.rendezvousservice.web.dto.StatutRdvRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(" /internal/api/v1/rendezvous")
public class RendezVousController {
    private final RendezVousService rendezVousService;
    public RendezVousController(RendezVousService rendezVousService){
        this.rendezVousService = rendezVousService;
    }
    @PostMapping
    public RendezVous createRdv(@RequestBody RendezVous rendezVous){
        return rendezVousService.create(rendezVous);
    }
    @GetMapping
    public List<RendezVous> list(){
        return rendezVousService.list();
    }
    @GetMapping("/{idRendezVous}")
    public RendezVous getById(@PathVariable Long idRendezVous){
        return rendezVousService.getById(idRendezVous);
    }
    @GetMapping("/patient/{idPatient}")
    public List<RendezVous> getPatientById(@PathVariable Long idPatient){
        return rendezVousService.findPatientById(idPatient);
    }
    @GetMapping ("/medecin/{idMedecin}")
    public List<RendezVous> getMedecinById(@PathVariable Long idMedecin){
        return rendezVousService.findMedecinById(idMedecin);
    }
    @PutMapping("/{idRendezVous}")
    public RendezVous modifier(@PathVariable Long idRendezVous, @RequestBody RendezVous NewRendezVous){
        return rendezVousService.modifierRendezVous(idRendezVous,NewRendezVous);
    }
    @PatchMapping("/{idRendezVous}/statut")
    public RendezVous modifierStatut(@PathVariable Long idRendezVous,@RequestBody StatutRdvRequest request){
        return rendezVousService.changerStatutRDV(idRendezVous,request.getStatut());

    }
    @DeleteMapping("/{idRendezVous}")
    public void delete(@PathVariable Long idRendezVous){
        rendezVousService.delete(idRendezVous);
    }
}
