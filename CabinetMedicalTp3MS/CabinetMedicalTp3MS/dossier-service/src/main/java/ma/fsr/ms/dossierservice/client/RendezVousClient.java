package ma.fsr.ms.dossierservice.client;

import ma.fsr.ms.dossierservice.dto.RendezVousDto;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Component
public class RendezVousClient {
private final RestTemplate restTemplate = new RestTemplate();
public List<RendezVousDto> getRendezVousById(Long idPatient){
    RendezVousDto[] rendezVousArray =  restTemplate.getForObject("http://localhost:8084/internal/api/v1/rendezvous/patient/"+idPatient, RendezVousDto[].class);
return Arrays.asList(rendezVousArray);
}
}
