package tn.esprit.hamzamraihi4ieit.WebController.exception;

// regle metier non respectee (ex. immatriculation deja utilisee) -> 409
public class BusinessException extends RuntimeException {
    public BusinessException(String message) {
        super(message);
    }
}
