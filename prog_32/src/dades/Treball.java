package dades;

import java.time.LocalDateTime;

public class Treball {
    /* Atributs  */
    private String codi;
    private Maquina maquina;
    private Usuari usuari;
    private String material;
    private LocalDateTime dataSolicitud;
    private double duradaHores;
    private double quantitatMaterial;
    private String estat; /* pendent, en curs o acabat */
    private LocalDateTime dataFinal;

    /* Constructor Treball */
    public Treball(String codi, Maquina maquina, Usuari usuari, String material, LocalDateTime dataSolicitud,
        double duradaHores, double quantitatMaterial)
        {
            this.codi = codi;
            this.maquina = maquina;
            this.material = material;
            this.dataSolicitud = dataSolicitud;
            this.duradaHores = duradaHores;
            this.quantitatMaterial = quantitatMaterial;
            this.estat = "pendent";
            this.dataFinal = null;
    }

    /* Getters */
    public String getCodi(){
        return codi;
    }
    public Maquina getMaquina(){
        return maquina;
    }
    public Usuari getUsuari(){
        return usuari;
    }
    public String getMaterial(){
        return material;
    }
    public LocalDateTime getDataSolicitud(){
        return dataSolicitud;
    }
    public double getDuradaHores(){
        return duradaHores;
    }
    public double getQuantitatMaterial(){
        return quantitatMaterial;
    }
    public String getEstat(){
        return estat;
    }
    private LocalDateTime getDataFinal(){
        return dataFinal;
    }    
}