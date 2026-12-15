package dades;

public class Investigador extends Usuari{
    private String departament;
    private String codiProjecte;
    private static final double DESCOMPTE = 1;
    private static final int LIMIT_TREBALLS = 5;

    /**
     * Constructor d'Investigador.
     * @param alias Àlies únic.
     * @param nom Nom real.
     * @param correu Correu electrònic.
     * @param departament Departament al qual pertany.
     * @param codiProjecte Codi del projecte de recerca al qual s'imputen les despeses.
     */
    public Investigador(String alias, String nom, String correu, String departament, String codiProjecte) {
        super(alias, nom, correu);
        this.departament = departament;
        this.codiProjecte = codiProjecte;
    }

    public String getDepartament() {
        return departament;
    }

    public String getCodiProjecte() {
        return codiProjecte;
    }

    /**
     * Els investigadors poden tenir com a màxim 5 treballs pendents o en curs.
     */
    @Override
    public int getMaxTreballsPendents() {
        return LIMIT_TREBALLS;
    }


    /**
     * Paguen el cost d'ús sense descompte (100%).
     */
    @Override
    public double calcularImportFinal(double costUsBase) {
        return costUsBase * DESCOMPTE;
    }

    @Override
    public String getTipus() {
        return "INVESTIGADOR";
    }
        
    /**
     * Format per al fitxer de text separat per ';'.
     * Exemple: INVESTIGADOR;mserra;Marta Serra;marta.serra@urv.cat;DEIM;PROJ-2026-01
     */
    @Override
    public String aFormatFitxer() {
        String linia = "INVESTIGADOR;" + getAlias() + ";" + getNom() + ";" + getCorreu() + ";" + departament + ";" + codiProjecte;
        return linia;
    }

    @Override
    public String toString() {
        String text = "Investigador [Alias: " + getAlias() + ", Nom: " + getNom() + ", Dept: " + departament + ", Projecte: " + codiProjecte + "]";
        return text;
    }

    

    
}
