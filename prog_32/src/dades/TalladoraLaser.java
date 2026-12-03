package dades;

public class TalladoraLaser extends Maquina{
    private static final double PREU_HORA = 15.0;
    private static final int MAX_HORES = 2; 

    private double potencia_W;  
    private double amplada_treball;    
    private double profunditat_treball;   
    
    public TalladoraLaser(String codi ,String model,String laboratori, double potencia_W, double amplada_treball, double profunditat_treball){
        super(codi, model, laboratori);

        this.potencia_W = potencia_W;
        this.amplada_treball = amplada_treball; 
        this.profunditat_treball = profunditat_treball;
    }

    public double getpotencia_W(){return this.potencia_W;}
    public double getamplada_treball(){return this.amplada_treball;}
    public double getprofunditat_treball(){return this.profunditat_treball;}
}
