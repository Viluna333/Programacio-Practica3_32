package dades;

public class TalladoraLaser extends Maquina{
    private static final double PREU_HORA = 15.0;
    private static final int MAX_HORES = 2; 

    private double potencia_W;  
    private double amplada_treball;    
    private double profunditat_treball;   
    
    /**
     * Constructor de TalladoraLaser
     * 
     * @param codi codi de maquina
     * @param model model de la maquina
     * @param laboratori laboratori on es troba la maquina
     * @param potencia_W la potencia de la talladora en wats
     * @param amplada_treball l'amplada del treball
     * @param profunditat_treball la profunditat del treball
     */
    public TalladoraLaser(String codi ,String model,String laboratori, double potencia_W, double amplada_treball, double profunditat_treball){
        super(codi, model, laboratori);
        if (potencia_W <= 0 ) {
            throw new IllegalArgumentException("Valor d'argument potencia_W erroni" );
        }
        if (amplada_treball <= 0) {
            throw new IllegalArgumentException("Valor d'argument amplada_treball erroni");
        }
        if (profunditat_treball <= 0) {
            throw new IllegalArgumentException("Valor d'argument profunditat_treball erroni");
        }
        
        this.potencia_W = potencia_W;
        this.amplada_treball = amplada_treball; 
        this.profunditat_treball = profunditat_treball;
    }

    public double getpotencia_W(){return this.potencia_W;}
    public double getamplada_treball(){return this.amplada_treball;}
    public double getprofunditat_treball(){return this.profunditat_treball;}

    /*
    *Retorna el tipus de la maquina
    */
    @Override
    public String getTipus() {
        return "LASER";
    }
    /**    
     * toString() de TalladoraLaser que mostra el contingut de la maquina especifica i els general
     * 
     */
    @Override
    public String toString(){
        return super.toString() 
        + "Potencia en Wats: " + potencia_W + "W "
        + "Amplada de treball: " + amplada_treball + "mm "
        + "Profunditat de treball: " + profunditat_treball + "mm.";
    }
    /**
     * Format per al fitxer de text separat per ';'
     * 
     */
    @Override
    public String aFormatFitxer() {
        return "LASER;" + getCodi() + ";" + getModel() + ";" + getLaboratori() + ";"
         + this.potencia_W + ";" + this.amplada_treball + ";" + this.profunditat_treball;
    }
    
    /**
     * Calcula el cost en euros de la operacio amb la maquina
     * 
     * @param hores hores totals d'us de la talladora laser
     * @return cost total de us maquina
     */
    @Override
    public double  CalculaCost(double hores, double quantitatMaterial){
        double cost = -1.0;

        if(hores <= MAX_HORES){
            cost = hores * PREU_HORA;
        }

        return cost;

    }
    /**
     * Comprova si la cortadora làser admet el material indicat
     * En aquest cas només s'accepta el valor "cap" (sense material consumible)
     *
     * @param material nom del material sol·licitat per al treball
     * @return si el material no és nul i equival a "cap"
     */
    @Override 
    public boolean suportaMaterial(String material) {
        return material != null && material.trim().equalsIgnoreCase("cap");
    }
    /**
     * Comprova si la durada i la quantitat de material estan dins dels límits permesos per la talladora làser
     *
     * @param duradaHores durada estimada del treball en hores
     * @param quantitatMaterial quantitat de material del treball
     * @return si es compleixen tots els límits
     */
    @Override
    public boolean dinsLimits(double duradaHores, double quantitatMaterial) {
        return duradaHores > 0 && duradaHores <= 2.0 && quantitatMaterial == 0;
    }

}
