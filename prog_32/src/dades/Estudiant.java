package dades;

public class Estudiant extends Usuari{
    private String ensenyament;
    private int anyInici;
<<<<<<< HEAD
    private static final double DESCOMPTE = 0.50;
    private static final int LIMIT_TREBALLS = 2;
=======
    private static double DESCOMPTE = 0.50;
    private static int LIMIT_TREBALLS = 2;
>>>>>>> 1246dc81c567c040096b71504ebde36c7bd81cc7

    /**
     * Constructor d'Estudiant.
     * @param alias Àlies únic.
     * @param nom Nom real.
     * @param correu Correu electrònic.
     * @param ensenyament Ensenyament en el qual està matriculat.
     * @param anyInici Any d'inici dels estudis.
     */
    public Estudiant(String alias, String nom, String correu, String ensenyament, int anyInici) {
        super(alias, nom, correu);
        this.ensenyament = ensenyament;
        this.anyInici = anyInici;
    }

    /**
     * Els estudiants poden tenir com a màxim 2 treballs pendents o en curs.
     */
    @Override
    public int getMaxTreballsPendents() {
        return LIMIT_TREBALLS;
    }

    /**
     * Aplica el descompte dels estudiants (es una constant) al cost d'ús de la màquina.
     */
    @Override
    public double calcularImportFinal(double costUsBase) {
        return costUsBase * DESCOMPTE;
    }


    /**
     * Format per al fitxer de text separat per ';'.
     * Exemple: ESTUDIANT;arnau;Arnau Sellwood;arnau@urv.cat;Enginyeria Informatica;2025
     */
    @Override
    public String aFormatFitxer() {
        String linia = "ESTUDIANT;" + getAlias() + ";" + getNom() + ";" + getCorreu() + ";" + ensenyament + ";" + anyInici;
        return linia;
    }

    @Override
    public String toString() {
        String text = "Estudiant [Alias: " + getAlias() + ", Nom: " + getNom() + ", Ensenyament: " + ensenyament + "]";
        return text;
    }
    

}