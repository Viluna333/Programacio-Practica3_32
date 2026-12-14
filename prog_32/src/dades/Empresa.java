package dades;

public class Empresa extends Usuari{
    private String cif;
    private String personaContacte;
    private static final double RECARREC = 1.30;
    private static final int LIMIT_TREBALLS = 3;

    /**
     * Constructor d'Empresa.
     * @param alias Àlies únic.
     * @param nom Nom de l'empresa.
     * @param correu Correu electrònic.
     * @param cif CIF de l'empresa.
     * @param personaContacte Nom de la persona de contacte.
     */
    public Empresa(String alias, String nom, String correu, String cif, String personaContacte) {
        super(alias, nom, correu);
        this.cif = cif;
        this.personaContacte = personaContacte;
    }
    
    public String getCif() {
        return cif;
    }

    public String getPersonaContacte() {
        return personaContacte;
    }

    /**
     * Les empreses poden tenir com a màxim 3 treballs pendents o en curs.
     */
    @Override
    public int getMaxTreballsPendents() {
        return LIMIT_TREBALLS;
    }

    @Override
    public String getTipus() {
        return "EMPRESA";
    }
    /**
     * Aplica un recàrrec del 30% al cost d'ús de la màquina (cost * 1.30).
     */
    @Override
    public double calcularImportFinal(double costUsBase) {
        double res = costUsBase * RECARREC;
        return res;
    }

    /**
     * Format per al fitxer de text separat per ';'.
     * Exemple: EMPRESA;techsol;Tech Solutions SL;info@techsol.com;B12345678;Joan Garcia
     */
    @Override
    public String aFormatFitxer() {
        String linia = "EMPRESA;" + getAlias() + ";" + getNom() + ";" + getCorreu() + ";" + cif + ";" + personaContacte;
        return linia;
    }

    @Override
    public String toString() {
        String text = "Empresa [Alias: " + getAlias() + ", Nom: " + getNom() + ", CIF: " + cif + ", Contacte: " + personaContacte + "]";
        return text;
    }
}
