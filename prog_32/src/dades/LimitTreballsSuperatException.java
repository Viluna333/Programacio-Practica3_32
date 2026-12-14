package dades;

/**
 * Excepció pròpia que es llança quan un usuari intenta enviar un nou treball
 * però ja ha assolit el nombre màxim de treballs pendents o en curs permesos.
 */
public class LimitTreballsSuperatException extends Exception {

    /**
     * Constructor de l'excepció amb un missatge descriptiu de l'error.
     * @param missatge Descripció del motiu de l'error (ex: límit superat per al tipus d'usuari).
     */
    public LimitTreballsSuperatException(String missatge) {
        super(missatge);
    }
}