package dades;

public class ImpressoraResina extends Maquina{

    private static final double PREU_HORA = 2.5;
    private static final double PREU_ML_RESINA = 0.15;
    private static final int MAX_HORES = 12; 

    private double capacitat_tanc_ml;  //en ml
    private double resolucio_micres;   //en micres

    /**
     * Constructor de ImpressoraResina
     * 
     * 
     * @param codi codi de maquina
     * @param model model de la maquina
     * @param laboratori laboratori on es troba la maquina
     * @param capacitat_tanc_ml capacitat del tanc de resina en ml
     * @param resolucio_micres la resolucio de les micres de l'impresio
     */
    public ImpressoraResina(String codi ,String model,String laboratori, double capacitat_tanc_ml, double resolucio_micres){
        super(codi, model, laboratori);
        if(capacitat_tanc_ml <= 0){
            throw new IllegalArgumentException("Valor d'argument capacitat_tanc_ml erroni");
        }
        if (resolucio_micres <= 0) {
            throw new IllegalArgumentException("Valor d'argument resolucio_micres erroni" );
        }
        
        this.capacitat_tanc_ml = capacitat_tanc_ml;
        this.resolucio_micres = resolucio_micres;
    }

    public double getcapacitat_tanc_ml(){return this.capacitat_tanc_ml;}
    public double getresolucio_micres(){return this.resolucio_micres;}

    /*
    *Retorna el tipus de la maquina
    */
    @Override
    public String getTipus() {
        return "RESINA";
    }
    /**    
     * toString() de ImpressoraResina que mostra el contingut de la maquina especifica i els general
     * 
     */
    @Override
    public String toString(){
        return super.toString() 
        + "Capacitat del tanc en ml: " + capacitat_tanc_ml + "ml "
        + "Relesolucio de la impresio: " + resolucio_micres + "micres.";
    }

    /**
     * Format per al fitxer de text separat per ';'
     * 
     */
    @Override
    public String aFormatFitxer() {
        return "RESINA;" + getCodi() + ";" + getModel() + ";" + getLaboratori() + ";"
         + this.capacitat_tanc_ml + ";" + this.resolucio_micres;
    }

    /**
     * Calcularem el cost tenin en compte la resina utilitzada i les hores. Tambe comprovant els limits.
     * 
     * @param ml_resina ml de resina usades
     * @param hores temps d'us en hores
     * @return cost total de treball amb impresora de resina
     */
    @Override
    public double CalculaCost(double hores, double ml_resina){
        double cost = -1;

        if(hores <= MAX_HORES && ml_resina <= this.capacitat_tanc_ml){
            cost = hores*PREU_HORA + ml_resina * PREU_ML_RESINA;   
        }

        return cost;
    }

    /**
     * Comprova si la impressora de resina admet el material indicat.
     *
     * @param material nom del material sol·licitat per al treball
     * @return si el material no és nul i equival a "resina"
     */
    @Override 
    public boolean suportaMaterial(String material) {
        return material != null && material.trim().equalsIgnoreCase("resina");
    }
    
    /**
     * Comprova si la durada i la quantitat de resina estan dins dels límits permesos per la impressora.
     *
     * @param duradaHores durada estimada del treball en hores
     * @param quantitatMaterial quantitat de resina requerida en ml
     * @return si es compleixen tots els límits
     */
    @Override
    public boolean dinsLimits(double duradaHores, double quantitatMaterial) {
        return duradaHores > 0 && duradaHores <= 12.0 && quantitatMaterial > 0 && quantitatMaterial <= this.capacitat_tanc_ml;
    }

}