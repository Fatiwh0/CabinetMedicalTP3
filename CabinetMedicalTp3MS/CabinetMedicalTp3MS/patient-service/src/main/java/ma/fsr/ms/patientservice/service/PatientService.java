package ma.fsr.ms.patientservice.service;

import ma.fsr.ms.patientservice.model.Patient;
import ma.fsr.ms.patientservice.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
@Service
public class PatientService {
    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public Patient create(Patient patient) {
        if (patient.getNom() == null) {
            throw new RuntimeException("Le nom du patient est obligatoire");
        }
        if (patient.getTelephone() == null) {
            throw new RuntimeException("Le téléphone du patient est obligatoire");
        }
        if (patient.getDateNaissance().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La date de naissance ne peut pas être future");
        }
        return patientRepository.save(patient);
    }
    public List<Patient> list(){
        return patientRepository.findAll();
    }
    public Patient getById(Long idPatient){
        Patient patient = patientRepository.findById(idPatient).orElseThrow(()-> new RuntimeException("Patient introuvable : id = "+idPatient));
        return patient;
    }
    public Patient modifierPatient(Long idPatient, Patient NewPatient){
        Patient patient = patientRepository.findById(idPatient).orElseThrow(() -> new RuntimeException("Patient introuvable : id = "+idPatient));
        patient.setNom(NewPatient.getNom());
        patient.setGenre(NewPatient.getGenre());
        patient.setTelephone(NewPatient.getTelephone());
        patient.setDateNaissance(NewPatient.getDateNaissance());
       return patientRepository.save(patient);
    }
    public void delete(Long idPatient){
        Patient patient = patientRepository.findById(idPatient).orElseThrow(() -> new RuntimeException("Patient introuvable : id = "+idPatient));
            patientRepository.delete(patient);
    }
}

