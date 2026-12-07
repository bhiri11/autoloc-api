package tn.esprit.autoloc.exception;

public class MultipleChoicesException extends RuntimeException {

    public MultipleChoicesException(String ressource, String attribut, Object valeur) {
        super(ressource + " trouvé(e) plusieurs fois avec " + attribut + " = " + valeur);
    }
}
