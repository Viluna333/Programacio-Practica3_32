package dades;

import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Classe que gestiona una llista de treballs mitjançant un array propi.
 */
public class LlistaTreballs implements Serializable {

    private Treball[] llista;
    private int numElements;

    /* Constructor */
    /**
     * Inicialitza la llista amb capacitat per defecte de 10 elements.
     */
    public LlistaTreballs() {
        this.llista = new Treball[10];
        this.numElements = 0;
    }
    /**
     * Inicialitza la llista amb la capacitat indicada (o 10 si no és vàlida).
     *
     * @param mida Mida inicial de l'array.
     */
    public LlistaTreballs(int mida) {
        if (mida <= 0) {
            mida = 10;
        }
        this.llista = new Treball[mida];
        this.numElements = 0;
    }
    /**
     * Guarda la llista completa en un fitxer serialitzat.
     *
     * @param nomFitxer Ruta del fitxer de destinació.
     * @throws IOException Si hi ha un error d'entrada o sortida.
     */
    public void guardarFitxer(String nomFitxer) throws IOException {
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomFitxer));
        oos.writeObject(this);
        oos.close();
    }

    /**
     * Carrega una llista de treballs des d'un fitxer serialitzat.
     *
     * @param nomFitxer Ruta del fitxer d'origen.
     * @return La llista carregada.
     * @throws IOException Si hi ha un error d'entrada o sortida.
     * @throws ClassNotFoundException Si no es troba la classe en deserialitzar.
     */
    public void carregarFitxer(String nomFitxer, LlistaMaquines maquines, LlistaUsuaris usuaris) throws IOException {
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    try (BufferedReader br = new BufferedReader(new FileReader(nomFitxer))) {
        String linia;
        while ((linia = br.readLine()) != null) {
            linia = linia.trim();
            if (linia.isEmpty() || linia.startsWith("#")) {
                continue;
            }

            String[] parts = linia.split(";");
            if (parts.length < 8) {
                continue;
            }

            String codi = parts[0].trim();
            String codiMaquina = parts[1].trim();
            String aliasUsuari = parts[2].trim();
            String material = parts[3].trim();
            LocalDateTime dataSolicitud = LocalDateTime.parse(parts[4].trim(), formatter);
            double duradaHores = Double.parseDouble(parts[5].trim());
            double quantitatMaterial = Double.parseDouble(parts[6].trim());
            String estat = parts[7].trim();

            Maquina m = maquines.buscarMaquina(codiMaquina);
            Usuari u = usuaris.buscarUsuari(aliasUsuari);

            if (m != null && u != null) {
                Treball t = new Treball(codi, m, u, material, dataSolicitud, duradaHores, quantitatMaterial);
                t.setEstat(estat);
                try {
                    this.afegir(t);
                } catch (Exception e) {
                    System.out.println("Avís afegint treball " + codi + ": " + e.getMessage());
                }
            }
        }
    }
}

    /**
     * Retorna el treball de la posició indicada.
     *
     * @param index Posició dins la llista.
     * @return El treball corresponent o null si l'índex és fora de rang.
     */
    public Treball getTreball(int index) {
        Treball trobat = null;
        if (index >= 0 && index < numElements) {
            trobat = llista[index];
        }
        return trobat;
    }

    /**
     * Afegeix un treball a la llista i amplia l'array si cal.
     *
     * @param treball Treball a afegir.
     */
    public void afegir(Treball treball) {
        if (treball != null) {
            if (numElements == llista.length) {
                Treball[] nouArray = new Treball[llista.length * 2];
                for (int i = 0; i < numElements; i++) {
                    nouArray[i] = llista[i];
                }
                llista = nouArray;
            }
            llista[numElements] = treball;
            numElements++;
        }
    }

    private String obtenirAliasUsuari(Treball t) {
        String alias = null;
        if (t != null) {
            alias = t.getAliasUsuari();
            if (alias == null && t.getUsuari() != null) {
                alias = t.getUsuari().getAlias();
            }
        }
        return alias;
    }

    private String obtenirCodiMaquina(Treball t) {
        String codi = null;
        if (t != null) {
            codi = t.getCodiMaquina();
            if (codi == null && t.getMaquina() != null) {
                codi = t.getMaquina().getCodi();
            }
        }
        return codi;
    }

    /**
     * Cerca un treball pel seu codi.
     *
     * @param codi Codi del treball.
     * @return El treball trobat o null si no existeix.
     */
    public Treball cercarPerCodi(String codi) {
        Treball resultat = null;
        if (codi != null) {
            for (int i = 0; i < numElements; i++) {
                if (resultat == null && llista[i] != null && codi.equalsIgnoreCase(llista[i].getCodi())) {
                    resultat = llista[i];
                }
            }
        }
        return resultat;
    }

    /**
     * Compta quants treballs té un usuari en estat "pendent" o "en curs".
     *
     * @param aliasUsuari Àlies de l'usuari.
     * @return Nombre de treballs pendents o en curs.
     */
    public int comptarPendentsOEnCursUsuari(String aliasUsuari) {
        int total = 0;
        if (aliasUsuari != null) {
            for (int i = 0; i < numElements; i++) {
                Treball t = llista[i];
                String aliasTreball = obtenirAliasUsuari(t);
                if (t != null && aliasTreball != null
                        && aliasUsuari.equalsIgnoreCase(aliasTreball)) {
                    String estat = t.getEstat();
                    if ("pendent".equalsIgnoreCase(estat) || "en curs".equalsIgnoreCase(estat)) {
                        total++;
                    }
                }
            }
        }
        return total;
    }
    /**
     * Compta quants treballs en estat "pendent" té assignats una màquina.
     *
     * @param codiMaquina Codi de la màquina.
     * @return Nombre de treballs pendents de la màquina.
     */
    public int comptarPendentsMaquina(String codiMaquina) {
        int total = 0;
        if (codiMaquina != null) {
            for (int i = 0; i < numElements; i++) {
                Treball t = llista[i];
                String codiTreball = obtenirCodiMaquina(t);
                if (t != null && codiTreball != null
                        && codiMaquina.equalsIgnoreCase(codiTreball)
                        && "pendent".equalsIgnoreCase(t.getEstat())) {
                    total++;
                }
            }
        }
        return total;
    }
        /**
     * Suma les hores de durada dels treballs d'un usuari.
     *
     * @param aliasUsuari Àlies de l'usuari.
     * @return Total d'hores acumulades.
     */
    public double calcularHoresUsuari(String aliasUsuari) {
        double hores = 0.0;
        if (aliasUsuari != null) {
            for (int i = 0; i < numElements; i++) {
                Treball t = llista[i];
                String aliasTreball = obtenirAliasUsuari(t);
                if (t != null && aliasTreball != null
                        && aliasUsuari.equalsIgnoreCase(aliasTreball)) {
                    hores += t.getDuradaHores();
                }
            }
        }
        return hores;
    }

    /**
     * Calcula les hores d'espera acumulades en una màquina (treball en curs i pendents).
     *
     * @param codiMaquina Codi de la màquina.
     * @return Hores d'espera estimades.
     */
    public double calcularTempsEsperaMaquina(String codiMaquina) {
        double horesEspera = 0.0;
        if (codiMaquina != null) {
            for (int i = 0; i < numElements; i++) {
                Treball t = llista[i];
                String codiTreball = obtenirCodiMaquina(t);
                if (t != null && codiTreball != null
                        && codiMaquina.equalsIgnoreCase(codiTreball)) {
                    String estat = t.getEstat();
                    if ("en curs".equalsIgnoreCase(estat) || "pendent".equalsIgnoreCase(estat)) {
                        horesEspera += t.getDuradaHores();
                    }
                }
            }
        }
        return horesEspera;
    }

    public Treball cercarEnCursMaquina(String codiMaquina) {
        Treball actualEnCurs = null;
        if (codiMaquina != null) {
            for (int i = 0; i < numElements; i++) {
                Treball t = llista[i];
                String codiTreball = obtenirCodiMaquina(t);
                if (actualEnCurs == null && t != null && codiTreball != null
                        && codiMaquina.equalsIgnoreCase(codiTreball)
                        && "en curs".equalsIgnoreCase(t.getEstat())) {
                    actualEnCurs = t;
                }
            }
        }
        return actualEnCurs;
    }
    /**
     * Retorna el primer treball "pendent" d'una màquina segons l'ordre de la llista.
     *
     * @param codiMaquina Codi de la màquina.
     * @return El següent treball pendent o null si no n'hi ha.
     */
    public Treball cercarSeguentPendentMaquina(String codiMaquina) {
        Treball seguent = null;
        if (codiMaquina != null) {
            for (int i = 0; i < numElements; i++) {
                Treball t = llista[i];
                String codiTreball = obtenirCodiMaquina(t);
                if (seguent == null && t != null && codiTreball != null
                        && codiMaquina.equalsIgnoreCase(codiTreball)
                        && "pendent".equalsIgnoreCase(t.getEstat())) {
                    seguent = t;
                }
            }
        }
        return seguent;
    }

    /**
     * Calcula els dies transcorreguts des de la sol·licitud fins a la data indicada.
     *
     * @param treball Treball a consultar.
     * @param dataActual Data i hora de referència.
     * @return Nombre de dies (mínim 0).
     */
    public int diesEspera(Treball treball, LocalDateTime dataActual) {
        int dies = 0;
        if (treball != null && treball.getDataSolicitud() != null && dataActual != null) {
            LocalDateTime dataAux = treball.getDataSolicitud().plusDays(1);
            while (!dataAux.isAfter(dataActual)) {
                dies++;
                dataAux = dataAux.plusDays(1);
            }
        }
        return dies;
    }

    /**
     * Elimina el treball amb el codi indicat i compacta l'array.
     *
     * @param codi Codi del treball a eliminar.
     * @return true si s'ha eliminat, false si no s'ha trobat.
     */
    public boolean eliminarPerCodi(String codi) {
        boolean esborrat = false;
        if (codi != null) {
            int pos = -1;
            for (int i = 0; i < numElements; i++) {
                if (pos == -1 && llista[i] != null && codi.equalsIgnoreCase(llista[i].getCodi())) {
                    pos = i;
                }
            }
            if (pos != -1) {
                for (int j = pos; j < numElements - 1; j++) {
                    llista[j] = llista[j + 1];
                }
                llista[numElements - 1] = null;
                numElements--;
                esborrat = true;
            }
        }
        return esborrat;
    }

    /**
     * Retorna una representació en text dels treballs de la llista.
     *
     * @return Text amb el contingut de la llista.
     */
    @Override
    public String toString() {
        String text;
        if (numElements == 0) {
            text = "No hi ha treballs a la llista.";
        } else {
            text = "Llista de treballs (" + numElements + "):\n";
            for (int i = 0; i < numElements; i++) {
                if (llista[i] != null) {
                    text = text + " - " + llista[i].toString() + "\n";
                }
            }
        }
        return text;
    }
    /**
     * Retorna el nombre de treballs guardats actualment a la llista.
     *
     * @return Quantitat d'elements actuals.
     */
    public int getNElem() {
        return numElements;
    }
}