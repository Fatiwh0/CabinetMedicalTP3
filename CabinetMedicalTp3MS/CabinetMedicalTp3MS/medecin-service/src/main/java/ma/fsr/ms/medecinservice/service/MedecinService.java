package ma.fsr.ms.medecinservice.service;

import ma.fsr.ms.medecinservice.model.Medecin;
import ma.fsr.ms.medecinservice.repository.MedecinRepository;
import ma.fsr.ms.medecinservice.web.MedecinController;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedecinService {
    private final MedecinRepository medecinRepository;
    public MedecinService(MedecinRepository medecinRepository){
        this.medecinRepository = medecinRepository;
    }

    public Medecin create(Medecin medecin){
        if(medecin.getNom() == null)
            throw  new RuntimeException("Le nom du médecin est obligatoire");
        if(medecin.getEmail() == null || !medecin.getEmail().contains("@"))
            throw new RuntimeException("L'email du médecin est invalide");
        if(medecin.getSpecialite() == null)
            throw new RuntimeException("La spécialité du médecin est obligatoire");
    return medecinRepository.save(medecin);
    }
    public Medecin getById(Long idMedecin){
        Medecin medecin = medecinRepository.findById(idMedecin).orElseThrow(()->new RuntimeException("Médecin introuvable : id = "+idMedecin));
        return medecin;
    }
    public List<Medecin> list(){
        return medecinRepository.findAll();
    }
    public Medecin modifierMedecin(Long idMedecin, Medecin NewMedecin){
        Medecin medecin = medecinRepository.findById(idMedecin).orElseThrow(()->new RuntimeException("Médecin introuvable : id = "+idMedecin));
    medecin.setNom(NewMedecin.getNom());
    medecin.setEmail(NewMedecin.getEmail());
    medecin.setSpecialite(NewMedecin.getSpecialite());
        return medecinRepository.save(medecin);
    }
    public void delete(Long idMedecin){
        Medecin medecin = medecinRepository.findById(idMedecin).orElseThrow(()->new RuntimeException("Medecin introuvable : id = "+idMedecin));
        medecinRepository.delete(medecin);
    }

}
