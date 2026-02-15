package ma.fsr.ms.rendezvousservice.web.dto;

import ma.fsr.ms.rendezvousservice.model.StatutRdv;

public class StatutRdvRequest {
    private StatutRdv statut;
    public StatutRdv getStatut(){
        return statut;
    }

    public void setStatut(StatutRdv statut) {
        this.statut = statut;
    }
}
