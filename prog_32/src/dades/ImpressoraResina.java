package dades;

public class ImpressoraResina extends Maquina{
    private static final double PREU_HORA = 2.5;
    private static final double PREU_ML_RESINA = 0.15;
    private static final int MAX_HORES = 12; 

    private double capacitat_tanc_ml;  //en ml
    private double resolucio_micres;       //en micres

    public ImpressoraResina(String codi ,String model,String laboratori, double capacitat_tanc_ml, double resolucio_micres){
        super(codi, model, laboratori);

        this.capacitat_tanc_ml = capacitat_tanc_ml;
        this.resolucio_micres = resolucio_micres;
    }

    public double getcapacitat_tanc_ml(){return this.capacitat_tanc_ml;}
    public double getresolucio_micres(){return this.resolucio_micres;}

}