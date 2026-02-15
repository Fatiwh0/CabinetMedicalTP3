package ma.fsr.ms.dossierservice.web;

import ma.fsr.ms.dossierservice.dto.DossierPatientDto;
import ma.fsr.ms.dossierservice.service.DossierService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/internal/api/v1/dossiers")
public class DossierController {
    private final DossierService dossierService;
    public DossierController(DossierService dossierService){
        this.dossierService = dossierService;
    }
    @GetMapping("/patient/{idPatient}")
    public DossierPatientDto creerDossier(@PathVariable Long idPatient){
        return dossierService.getDossierPatient(idPatient);

    }

}
