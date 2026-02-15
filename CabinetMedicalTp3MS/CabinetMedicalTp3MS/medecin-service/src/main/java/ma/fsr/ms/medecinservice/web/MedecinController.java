package ma.fsr.ms.medecinservice.web;

import ma.fsr.ms.medecinservice.model.Medecin;
import ma.fsr.ms.medecinservice.service.MedecinService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/internal/api/v1/medecins")
public class MedecinController {
    private final MedecinService medecinService;

    public MedecinController(MedecinService medecinService){
        this.medecinService = medecinService;
    }
    @PostMapping
    public Medecin create(@RequestBody Medecin medecin){
        return medecinService.create(medecin);
    }
    @GetMapping("/{idMedecin}")
    public Medecin get(@PathVariable Long idMedecin){
        Medecin medecin = medecinService.getById(idMedecin);
        return medecin;
    }
    @PutMapping("/{idMedecin}")
    public Medecin modifier(@PathVariable Long idMedecin,@RequestBody Medecin medecin){
       return medecinService.modifierMedecin(idMedecin, medecin);
    }
    @GetMapping
    public List<Medecin> medecinList(){
        return medecinService.list();
    }
    @DeleteMapping("/{idMedecin}")
    public void delete(@PathVariable Long idMedecin){
        medecinService.delete(idMedecin);
    }
}
