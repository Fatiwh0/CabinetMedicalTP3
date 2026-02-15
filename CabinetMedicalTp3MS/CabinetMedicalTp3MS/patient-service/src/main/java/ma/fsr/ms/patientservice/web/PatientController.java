package ma.fsr.ms.patientservice.web;

import ma.fsr.ms.patientservice.model.Patient;
import ma.fsr.ms.patientservice.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/internal/api/v1/patients")

public class PatientController {
    @Autowired
 private final PatientService patientService;
 public PatientController(PatientService patientService){
     this.patientService = patientService;
 }
@PostMapping
    public Patient create(@RequestBody Patient patient){
     return patientService.create(patient);
}
@GetMapping("/{idPatient}")
    public Patient get(@PathVariable Long id){
     return patientService.getById(id);
}
@GetMapping
    public List<Patient> patientList(){
     return patientService.list();
    }
@PutMapping("/{idPatient}")
public Patient modifier(@PathVariable Long idPatient, @RequestBody Patient patient){
    return patientService.modifierPatient(idPatient,patient);
}
@DeleteMapping("/{idPatient}")
    public void delete(@PathVariable Long idPatient){
     patientService.delete(idPatient);
}
}
