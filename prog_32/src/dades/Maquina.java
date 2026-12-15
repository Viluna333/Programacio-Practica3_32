package dades;

public abstract class Maquina{
    

    private final String codi;
    private String model;
    private String laboratori;

    /**
     * Constructor de Maquina
     * 
     * 
     * @param codi codi identificador de la maquina
     * @param model model de la maquina
     * @param laboratori laboratori on es troba la maquina
     */
    public Maquina(String codi, String model, String laboratori) {
        if(codi == null){
            throw new IllegalArgumentException("Valor d'argument codi erroni");
        }
        if (model == null) {
            throw new IllegalArgumentException("Valor d'argument model erroni" );
        }
        if (laboratori == null) {
            throw new IllegalArgumentException("Valor d'argument laboratori erroni" );
        }
        this.codi = codi;
        this.model = model;
        this.laboratori = laboratori;
    }

    //getters dels elements de Maquina
    public String getCodi() {return codi;}
    public String getModel() {return model;}
    public String getLaboratori() {return laboratori;}

    public abstract String getTipus();


    @Override 
    public String toString(){
        return "Codi: " + codi + ", Model: " + model + ", Laboratori: " + laboratori;
    }

    /**
     * Metode abstracte per calcular el cost total depenent de el tipus de maquina
     * 
     * @param hores quantitat de hores d'us a calcular
     * @param quantitatMaterial quantitat de materiat requerit per la impresio
     * @return retorna un double amb el preu en euros
     */
    public abstract double CalculaCost(double hores, double quantitatMaterial);


    /**
     * Metode abstracte per ficar en format les dades d'una maquina
     * 
     * @return retorna un String amb el format per carregar en un document
     */
    public abstract String aFormatFitxer();
    

    /**
     * Comprova si la màquina suporta el material indicat per al treball
     *
     * @param material nom del material a comprovar
     * @return si el material és compatible amb la màquina
     */
    public abstract boolean suportaMaterial(String material);

    /**
     * Comprova si la durada i la quantitat de material estan dins dels límits de la màquina
     *
     * @param duradaHores durada estimada del treball en hores
     * @param quantitatMaterial quantitat de material requerida
     * @return si es compleixen els límits
     */
    public abstract boolean dinsLimits(double duradaHores, double quantitatMaterial);
}