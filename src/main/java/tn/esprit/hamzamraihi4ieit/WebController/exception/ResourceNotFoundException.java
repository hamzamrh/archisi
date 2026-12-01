package tn.esprit.hamzamraihi4ieit.WebController.exception;

// ressource introuvable (vehicule, agence...) -> 404
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
