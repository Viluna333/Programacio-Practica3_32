package dades;

public class ImpressoraFilament extends Maquina{
    private static final double PREU_HORA = 1.5;
    private static final double PREU_G_FILAMENT = 0.05;
    private static final int MAX_HORES = 24;



    
    private double ampladaMax;
    private double profunditatMax;
    private double alcadaMax;   
    private double diametre;        //totes les mesures en mm

    
    public ImpressoraFilament(String codi ,String model,String laboratori, double ampladaMax, double profunditatMax, double alcadaMax, double diametre){
        super(codi, model, laboratori);

        this.ampladaMax = ampladaMax;
        this.profunditatMax = profunditatMax;
        this.alcadaMax = alcadaMax;
        this.diametre = diametre;
    }

    public double getampladaMax(){return this.ampladaMax;}
    public double getprofunditatMax(){return this.profunditatMax;}
    public double getalcadaMax(){return this.alcadaMax;}
    public double getdiametre(){return this.diametre;}

    @Override
    public String toString(){
        return super.toString() 
        + "Amplada Maxima: " + ampladaMax + "mm "
        + "Profunditat Maxima" 
    }




}