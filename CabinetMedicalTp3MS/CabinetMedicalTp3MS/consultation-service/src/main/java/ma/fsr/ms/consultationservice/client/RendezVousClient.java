package ma.fsr.ms.consultationservice.client;

import ma.fsr.ms.consultationservice.client.dto.RendezVousResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
@Component
public class RendezVousClient {
    private final RestTemplate restTemplate= new RestTemplate();
    public void verifierRendezVous(Long idRendezVous){
        restTemplate.getForObject("http://localhost:8084/internal/api/v1/rendezvous/"+idRendezVous,Object.class);
    }
    public RendezVousResponse getRendezVousById(Long idRendezVous){
        return restTemplate.getForObject("http://localhost:8084/internal/api/v1/rendezvous/"+idRendezVous,RendezVousResponse.class);
    }
}
