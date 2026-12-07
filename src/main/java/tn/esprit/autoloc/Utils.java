
package tn.esprit.autoloc;

public class Utils {

    // Constructeur privé pour empêcher l'instanciation
    private Utils() {
    }

    // Vérifier si une chaîne est valide ou non
    public static boolean isNotEmpty(String str) {
        return str != null && !str.trim().isEmpty();
    }
}
