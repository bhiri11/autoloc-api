package tn.esprit.autoloc.exception;

public class ResourceNotFoundException extends RuntimeException {

    // Recherche par identifiant
    public ResourceNotFoundException(String ressource, String id) {
        super(ressource + " introuvable avec l'identifiant " + id);
    }

    // Recherche par n'importe quel attribut et n'importe quel type de valeur
    public ResourceNotFoundException(String ressource, String attribut, Object valeur) {
        super(ressource + " introuvable avec " + attribut + " = " + valeur);
    }
}
