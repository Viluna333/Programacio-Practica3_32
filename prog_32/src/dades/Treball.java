package dades;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Treball implements Serializable {
    /* Atributs  */
    private String codi;
    private transient Maquina maquina;
    private transient Usuari usuari;
    private String codiMaquina;
    private String aliasUsuari;
    private String material;
    private LocalDateTime dataSolicitud;
    private double duradaHores;
    private double quantitatMaterial;
    private String estat; /* pendent, en curs o acabat */
    private LocalDateTime dataFinal;

    /* Constructor Treball */
    /**
     * Crea un nou treball en estat pendent i sense data de finalització.
     * @param codi
     * @param maquina
     * @param usuari
     * @param material
     * @param dataSolicitud
     * @param duradaHores
     * @param quantitatMaterial
     */
    public Treball(String codi, Maquina maquina, Usuari usuari, String material, LocalDateTime dataSolicitud,
        double duradaHores, double quantitatMaterial) {
        if (codi == null || codi.trim().isEmpty()) {
            throw new IllegalArgumentException("El codi del treball no pot estar buit.");
        }
        if (maquina == null) {
            throw new IllegalArgumentException("La màquina del treball no pot ser null.");
        }
        if (usuari == null) {
            throw new IllegalArgumentException("L'usuari del treball no pot ser null.");
        }
        if (material == null || material.trim().isEmpty()) {
            throw new IllegalArgumentException("El material del treball no pot estar buit.");
        }
        if (dataSolicitud == null) {
            throw new IllegalArgumentException("La data de sol·licitud no pot ser null.");
        }
        if (duradaHores <= 0) {
            throw new IllegalArgumentException("La durada en hores ha de ser major que zero.");
        }
        if (quantitatMaterial < 0) {
            throw new IllegalArgumentException("La quantitat de material no pot ser negativa.");
        }

        this.codi = codi;
        this.maquina = maquina;
        this.usuari = usuari;
        this.codiMaquina = maquina.getCodi();
        this.aliasUsuari = usuari.getAlias();
        this.material = material;
        this.dataSolicitud = dataSolicitud;
        this.duradaHores = duradaHores;
        this.quantitatMaterial = quantitatMaterial;
        this.estat = "pendent";
        this.dataFinal = null;
    }
    public String getCodiMaquina() {
        return codiMaquina;
    }

    public String getAliasUsuari() {
        return aliasUsuari;
    }

    public void assignarReferencies(Maquina maquina, Usuari usuari) {
        this.maquina = maquina;
        this.usuari = usuari;
        if (maquina != null) {
            this.codiMaquina = maquina.getCodi();
        }
        if (usuari != null) {
            this.aliasUsuari = usuari.getAlias();
        }
    }
    /* Getters */
    /**
     * @return El codi del treball.
     */
    public String getCodi(){
        return codi;
    }

    /**
     * @return La màquina del treball.
     */
    public Maquina getMaquina(){
        return maquina;
    }

    /**
     * @return L'usuari del treball.
     */
    public Usuari getUsuari(){
        return usuari;
    }
    /**
     * @return Tipus de material del treball.
     */
    public String getMaterial() {
    return material;
    }

    /**
     * @return La data de sol·licitud.
     */
    public LocalDateTime getDataSolicitud(){
        return dataSolicitud;
    }

    /**
     * @return La durada en hores.
     */
    public double getDuradaHores(){
        return duradaHores;
    }

    /**
     * @return La quantitat de material.
     */
    public double getQuantitatMaterial(){
        return quantitatMaterial;
    }

    /**
     * @return L'estat del treball.
     */
    public String getEstat(){
        return estat;
    }

    /**
     * @return La data de finalització o null.
     */
    public LocalDateTime getDataFinal(){
        return dataFinal;
    }

    /* Setters */
    /**
     * Modifica l'estat del treball ("pendent", "en curs" o "acabat") i
     * assigna dataFinal quan passa a "acabat".
     *
     * @param nouEstat Nou estat del treball.
     */
    public void setEstat(String nouEstat) {
        if (nouEstat != null && !nouEstat.trim().isEmpty()) {
            this.estat = nouEstat.trim();
            if ("acabat".equals(this.estat)) {
                if (this.dataFinal == null) {
                    this.dataFinal = LocalDateTime.now();
                }
            } 
            else {
                this.dataFinal = null;
            }
        }
    }

    /**
     * Passa el treball a estat "en curs".
     */
    public void posarEnCurs() {
        setEstat("en curs");
    }

    /**
     * Marca el treball com a "acabat".
     */
    public void acabar() {
        setEstat("acabat");
    }

    @Override
    public String toString() {
        return "Treball [codi = " + codi + ", maquina = " + maquina.getCodi()
                + ", usuari = " + usuari.getAlias() + ", material = " + material
                + ", hores = " + duradaHores + ", quantitat = " + quantitatMaterial
                + ", estat = " + estat + "]";
    }
}