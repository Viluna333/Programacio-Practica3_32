package dades;

public abstract class Usuari {
    private String alias;
    private String nom;
    private String correu;

    /**
     * Constructor de la classe abstracta Usuari.
     * @param alias Àlies únic que identifica l'usuari al taller.
     * @param nom Nom real de l'usuari.
     * @param correu Correu electrònic de contacte.
     */
    public Usuari(String alias, String nom, String correu){
        this.alias = alias;
        this.nom = nom;
        this.correu = correu;
    }
    
    public String getAlias(){
        return alias;
    }

    public String getNom() {
        return nom;
    }

    public String getCorreu(){
        return correu;
    }

    /**
     * Mètode abstracte per obtenir el límit de treballs pendents o en curs.
     * @return Nombre màxim de treballs.
     */
    public abstract int getMaxTreballsPendents();

    /**
     * Mètode abstracte per calcular l'import final aplicant la tarifa segons el tipus d'usuari.
     * @param costUsBase Cost calculat per la màquina.
     * @return Import final a pagar.
     */
    public abstract double calcularImportFinal(double costUsBase);

    /**
     * Mètode abstracte per convertir l'objecte al format de text separat per ';'.
     * @return Cadena de text formatada per al fitxer usuaris.txt.
     */
    public abstract String aFormatFitxer();
}


