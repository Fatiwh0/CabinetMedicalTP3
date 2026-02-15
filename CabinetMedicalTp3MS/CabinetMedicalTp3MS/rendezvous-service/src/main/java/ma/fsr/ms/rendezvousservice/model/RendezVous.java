package ma.fsr.ms.rendezvousservice.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jdk.jfr.DataAmount;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RendezVous {
    @Id
    @GeneratedValue
    private Long id;
    private LocalDate dateRDV;
    private StatutRdv statut = StatutRdv.PLANIFIE;
    private Long patientId;
    private Long medecinId;
}
