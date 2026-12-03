package tn.esprit.awelproj.exception;

/** Levée lorsqu'une ressource demandée (par identifiant) n'existe pas. */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
