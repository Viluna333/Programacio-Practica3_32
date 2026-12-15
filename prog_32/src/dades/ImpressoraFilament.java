package dades;

public class ImpressoraFilament extends Maquina{
    private static final double PREU_HORA = 1.5;
    private static final double PREU_G_FILAMENT = 0.05;
    private static final int MAX_HORES = 24;



    
    private double ampladaMax;
    private double profunditatMax;
    private double alcadaMax;   
    private double diametre;        //totes les mesures en mm

    /**
     * 
     * @param codi codi de maquina
     * @param model model de la maquina
     * @param laboratori laboratori on es troba la maquina
     * @param ampladaMax amplada maxima 
     * @param profunditatMax profunditat maxima
     * @param alcadaMax alcada maxima
     * @param diametre diametre de la peca
     */
    public ImpressoraFilament(String codi , String model, String laboratori, double ampladaMax, double profunditatMax, double alcadaMax, double diametre){
        super(codi, model, laboratori);

        if (ampladaMax <= 0) {
            throw new IllegalArgumentException("Valor d'argument ampladaMax erroni");
        }
        if(profunditatMax <= 0){
            throw new IllegalArgumentException("Valor d'argument profunditatMax erroni");
        }
        if(alcadaMax <= 0){
            throw new IllegalArgumentException("Valor d'argument alcadaMax erroni");
        }
        if(diametre <= 0){
            throw new IllegalArgumentException("Valor d'argument diametre erroni");
        }

        this.ampladaMax = ampladaMax;
        this.profunditatMax = profunditatMax;
        this.alcadaMax = alcadaMax;
        this.diametre = diametre;
    }

    public double getampladaMax(){return this.ampladaMax;}
    public double getprofunditatMax(){return this.profunditatMax;}
    public double getalcadaMax(){return this.alcadaMax;}
    public double getdiametre(){return this.diametre;}

    /*
    *Retorna el tipus de la maquina
    */
    @Override
    public String getTipus() {
        return "FILAMENT";
    }
    /**    
     * toString() de ImpressoraFilament que mostra el contingut de la maquina especifica i els general
     * 
     */
    @Override
    public String toString(){
        return super.toString() 
        + "Amplada Maxima: " + ampladaMax + "mm "
        + "Profunditat Maxima: " + profunditatMax + "mm "
        + "Alcada Maxima: " + alcadaMax + "mm "
        + "Diametre: " + diametre + "mm.";
    }
    /**
     * Format per al fitxer de text separat per ';'
     * 
     */
    @Override
    public String aFormatFitxer() {
        return "FILAMENT;" + getCodi() + ";" + getModel() + ";" + getLaboratori() + ";"
         + this.ampladaMax + ";" + this.profunditatMax + ";" + this.alcadaMax + ";" + this.diametre;

    }

    /**
     * calcula el cost en euros de ImpressoraFilament calculan amb hores de us i els grams de filament.
     * Mirar limit d'hores
     * 
     * 
     * @param hores tems d'us 
     * @param g_filament grams de filament utilitzats
     * @return cost en euros de l'us de l'impresora de filament
     */
    @Override
    public double CalculaCost(double hores, double g_filament){
        double cost = -1;
        if(hores <= MAX_HORES){
            cost = hores * PREU_HORA + g_filament * PREU_G_FILAMENT;
        }
        return cost;
    }
    
    /**
     * Comprova si la impressora de filament admet el material indicat
     *
     * @param material nom del material sol·licitat per al treball
     * @return si el material no és nul i equival a "filament"
     */
    @Override 
    public boolean suportaMaterial(String material) {
        return material != null && material.trim().equalsIgnoreCase("filament");
    }

    /**
     * Comprova si la durada i la quantitat de filament estan dins dels límits permesos per la impressora.
     *
     * @param duradaHores durada estimada del treball en hores
     * @param quantitatMaterial quantitat de filament requerida
     * @return si es compleixen tots els límits
     */
    @Override
    public boolean dinsLimits(double duradaHores, double quantitatMaterial) {
        return duradaHores > 0 && duradaHores <= 24.0 && quantitatMaterial > 0;
    }


}