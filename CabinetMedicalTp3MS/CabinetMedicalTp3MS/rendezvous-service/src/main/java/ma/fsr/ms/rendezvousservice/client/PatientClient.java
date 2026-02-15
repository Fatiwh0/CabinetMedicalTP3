package ma.fsr.ms.rendezvousservice.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class PatientClient {
    private final RestTemplate  restTemplate = new RestTemplate();
    public void verifierPatient(Long idPatient){
        restTemplate.getForObject("Http://localhost:8082/internal/api/v1/patients/"+idPatient,Object.class);
    }
}
