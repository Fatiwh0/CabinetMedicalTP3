package ma.fsr.ms.consultationservice.exception;

public class InvalidRapportException extends RuntimeException {
    public InvalidRapportException() {
        super("Rapport de consultation insuffisant.");
    }
}
