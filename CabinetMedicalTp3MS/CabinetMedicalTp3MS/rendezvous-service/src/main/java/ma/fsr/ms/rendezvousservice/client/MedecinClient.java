package ma.fsr.ms.rendezvousservice.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class MedecinClient {
    private final RestTemplate restTemplate = new RestTemplate();
    public void verifierMedecin(Long idMedecin){
        restTemplate.getForObject("http://localhost:8083/internal/api/v1/medecins/"+idMedecin,Object.class);
    }
}
