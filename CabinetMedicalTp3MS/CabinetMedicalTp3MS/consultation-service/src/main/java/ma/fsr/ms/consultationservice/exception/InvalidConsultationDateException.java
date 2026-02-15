package ma.fsr.ms.consultationservice.exception;

public class InvalidConsultationDateException extends RuntimeException {
    public InvalidConsultationDateException(String message) {
        super(message);
    }
}
