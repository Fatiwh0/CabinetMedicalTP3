package ma.fsr.ms.dossierservice.client;

import ma.fsr.ms.dossierservice.dto.ConsultationDto;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Component
public class ConsultationClient {
   private final RestTemplate restTemplate = new RestTemplate();
public List<ConsultationDto> getConsultationById(Long idPatient){
    ConsultationDto[] consultations = restTemplate.getForObject("http://localhost:8085/internal/api/v1/consultations/patient"+idPatient, ConsultationDto[].class);
return Arrays.asList(consultations);
}
}
