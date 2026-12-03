public class  Maquina{
    

    private final String codi;
    private String model;
    private String laboratori;




    @Override 
    public String toString(){
        return "Codi: " + codi + ", Model: " + model + ", Laboratori: " + laboratori;
    }

}