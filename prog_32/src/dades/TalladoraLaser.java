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

        this.potencia_W = potencia_W;
        this.amplada_treball = amplada_treball; 
        this.profunditat_treball = profunditat_treball;
    }

    public double getpotencia_W(){return this.potencia_W;}
    public double getamplada_treball(){return this.amplada_treball;}
    public double getprofunditat_treball(){return this.profunditat_treball;}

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
     * Calcula el cost en euros de la operacio amb la maquina
     * 
     * @param hores hores totals d'us de la talladora laser
     * @return cost total de us maquina
     */
    public double calculaCostTalladoraLaser(double hores){
        double cost = -1.0;

        if(hores <= MAX_HORES){
            cost = hores * PREU_HORA;
        }

        return cost;

    }


}
