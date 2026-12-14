package dades;

import java.time.LocalDateTime;

public class Treball {
    /* Atributs  */
    private String codi;
    private Maquina maquina;
    private Usuari usuari;
    private String material;/* Innecesari */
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
            this.usuari = usuari;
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
    public LocalDateTime getDataFinal(){
        return dataFinal;
    }
    public void setEstat(String estat) {
        if (estat == null) {
        throw new IllegalArgumentException("L'estat del treball no pot ser null.");
        }
        String estatNet = estat.trim().toLowerCase();
        if (!estatNet.equals("pendent") && !estatNet.equals("en curs") && !estatNet.equals("acabat")) {
            throw new IllegalArgumentException("Estat de treball no vàlid: " + estat);
        }
        this.estat = estatNet;
    }       
}