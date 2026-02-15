package ma.fsr.ms.dossierservice.client;

import ma.fsr.ms.dossierservice.dto.PatientDto;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class PatientClient {
private final RestTemplate restTemplate = new RestTemplate();
public PatientDto getPatientById(Long idPatient){
   return restTemplate.getForObject("http://localhost:8082/internal/api/v1/patients/"+idPatient,PatientDto.class);
}
}
