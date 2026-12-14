package dades;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

/**
 * Classe que gestiona una llista de treballs mitjançant un array propi.
 */
public class LlistaTreballs {

    private Treball[] elements;
    private int numElements;

    /**
     * Inicialitza la llista amb la capacitat indicada (o 10 si no és vàlida).
     *
     * @param mida Mida inicial de l'array.
     */
    public LlistaTreballs(int mida) {
        if (mida <= 0) {
            mida = 10;
        }
        this.elements = new Treball[mida];
        this.numElements = 0;
    }

    /**
     * Retorna el nombre de treballs guardats a la llista.
     *
     * @return Quantitat d'elements actuals.
     */
    public int getNumElements() {
        return numElements;
    }

    /**
     * Comprova si la llista està buida.
     *
     * @return true si no hi ha cap treball, false altrament.
     */
    public boolean estaBuida() {
        return numElements == 0;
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
            trobat = elements[index];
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
            if (numElements == elements.length) {
                Treball[] nouArray = new Treball[elements.length * 2];
                for (int i = 0; i < numElements; i++) {
                    nouArray[i] = elements[i];
                }
                elements = nouArray;
            }
            elements[numElements] = treball;
            numElements++;
        }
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
                if (resultat == null && elements[i] != null && codi.equalsIgnoreCase(elements[i].getCodi())) {
                    resultat = elements[i];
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
                Treball t = elements[i];
                if (t != null && t.getUsuari() != null
                        && aliasUsuari.equalsIgnoreCase(t.getUsuari().getAlias())) {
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
     * Suma les hores de durada dels treballs d'un usuari.
     *
     * @param aliasUsuari Àlies de l'usuari.
     * @return Total d'hores acumulades.
     */
    public double calcularHoresUsuari(String aliasUsuari) {
        double hores = 0.0;
        if (aliasUsuari != null) {
            for (int i = 0; i < numElements; i++) {
                Treball t = elements[i];
                if (t != null && t.getUsuari() != null
                        && aliasUsuari.equalsIgnoreCase(t.getUsuari().getAlias())) {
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
                Treball t = elements[i];
                if (t != null && t.getMaquina() != null
                        && codiMaquina.equalsIgnoreCase(t.getMaquina().getCodi())) {
                    String estat = t.getEstat();
                    if ("en curs".equalsIgnoreCase(estat) || "pendent".equalsIgnoreCase(estat)) {
                        horesEspera += t.getDuradaHores();
                    }
                }
            }
        }
        return horesEspera;
    }

    /**
     * Retorna el treball actualment "en curs" en una màquina.
     *
     * @param codiMaquina Codi de la màquina.
     * @return El treball en curs o null si la màquina no en té cap.
     */
    public Treball cercarEnCursMaquina(String codiMaquina) {
        Treball actualEnCurs = null;
        if (codiMaquina != null) {
            for (int i = 0; i < numElements; i++) {
                Treball t = elements[i];
                if (actualEnCurs == null && t != null && t.getMaquina() != null
                        && codiMaquina.equalsIgnoreCase(t.getMaquina().getCodi())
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
                Treball t = elements[i];
                if (seguent == null && t != null && t.getMaquina() != null
                        && codiMaquina.equalsIgnoreCase(t.getMaquina().getCodi())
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
    public long diesEspera(Treball treball, LocalDateTime dataActual) {
        long dies = 0;
        if (treball != null && treball.getDataSolicitud() != null && dataActual != null) {
            long diferencia = ChronoUnit.DAYS.between(treball.getDataSolicitud(), dataActual);
            if (diferencia > 0) {
                dies = diferencia;
            }
        }
        return dies;
    }

    /**
     * Filtra els treballs per estat.
     *
     * @param estat Estat buscat ("pendent", "en curs" o "acabat").
     * @return Nova LlistaTreballs amb les coincidències.
     */
    public LlistaTreballs filtrarPerEstat(String estat) {
        LlistaTreballs filtrada = new LlistaTreballs(numElements > 0 ? numElements : 1);
        if (estat != null) {
            for (int i = 0; i < numElements; i++) {
                Treball t = elements[i];
                if (t != null && estat.equalsIgnoreCase(t.getEstat())) {
                    filtrada.afegir(t);
                }
            }
        }
        return filtrada;
    }

    /**
     * Filtra els treballs d'un usuari.
     *
     * @param aliasUsuari Àlies de l'usuari.
     * @return Nova LlistaTreballs amb els treballs de l'usuari.
     */
    public LlistaTreballs filtrarPerUsuari(String aliasUsuari) {
        LlistaTreballs filtrada = new LlistaTreballs(numElements > 0 ? numElements : 1);
        if (aliasUsuari != null) {
            for (int i = 0; i < numElements; i++) {
                Treball t = elements[i];
                if (t != null && t.getUsuari() != null
                        && aliasUsuari.equalsIgnoreCase(t.getUsuari().getAlias())) {
                    filtrada.afegir(t);
                }
            }
        }
        return filtrada;
    }

    /**
     * Filtra els treballs en estat "pendent" d'un usuari.
     *
     * @param aliasUsuari Àlies de l'usuari.
     * @return Nova LlistaTreballs amb els pendents de l'usuari.
     */
    public LlistaTreballs filtrarPendentsUsuari(String aliasUsuari) {
        LlistaTreballs filtrada = new LlistaTreballs(numElements > 0 ? numElements : 1);
        if (aliasUsuari != null) {
            for (int i = 0; i < numElements; i++) {
                Treball t = elements[i];
                if (t != null && t.getUsuari() != null
                        && aliasUsuari.equalsIgnoreCase(t.getUsuari().getAlias())
                        && "pendent".equalsIgnoreCase(t.getEstat())) {
                    filtrada.afegir(t);
                }
            }
        }
        return filtrada;
    }

    /**
     * Filtra els treballs assignats a una màquina.
     *
     * @param codiMaquina Codi de la màquina.
     * @return Nova LlistaTreballs amb els treballs de la màquina.
     */
    public LlistaTreballs filtrarPerMaquina(String codiMaquina) {
        LlistaTreballs filtrada = new LlistaTreballs(numElements > 0 ? numElements : 1);
        if (codiMaquina != null) {
            for (int i = 0; i < numElements; i++) {
                Treball t = elements[i];
                if (t != null && t.getMaquina() != null
                        && codiMaquina.equalsIgnoreCase(t.getMaquina().getCodi())) {
                    filtrada.afegir(t);
                }
            }
        }
        return filtrada;
    }

    /**
     * Filtra els treballs acabats d'un usuari dins d'un mes i any concrets.
     *
     * @param aliasUsuari Àlies de l'usuari.
     * @param mes Mes (1-12).
     * @param any Any.
     * @return Nova LlistaTreballs amb els treballs trobats.
     */
    public LlistaTreballs filtrarAcabatsUsuariMes(String aliasUsuari, int mes, int any) {
        LlistaTreballs filtrada = new LlistaTreballs(numElements > 0 ? numElements : 1);
        if (aliasUsuari != null) {
            for (int i = 0; i < numElements; i++) {
                Treball t = elements[i];
                if (t != null && t.getUsuari() != null
                        && aliasUsuari.equalsIgnoreCase(t.getUsuari().getAlias())
                        && "acabat".equalsIgnoreCase(t.getEstat())) {
                    LocalDateTime data = (t.getDataFinal() != null) ? t.getDataFinal() : t.getDataSolicitud();
                    if (data != null && data.getMonthValue() == mes && data.getYear() == any) {
                        filtrada.afegir(t);
                    }
                }
            }
        }
        return filtrada;
    }

    /**
     * Filtra els treballs la data dels quals es troba entre inici i fi (inclosos).
     *
     * @param inici Data d'inici.
     * @param fi Data de fi.
     * @return Nova LlistaTreballs dins l'interval.
     */
    public LlistaTreballs filtrarEntreDates(LocalDateTime inici, LocalDateTime fi) {
        LlistaTreballs filtrada = new LlistaTreballs(numElements > 0 ? numElements : 1);
        if (inici != null && fi != null && !fi.isBefore(inici)) {
            for (int i = 0; i < numElements; i++) {
                Treball t = elements[i];
                if (t != null) {
                    LocalDateTime data = (t.getDataFinal() != null) ? t.getDataFinal() : t.getDataSolicitud();
                    if (data != null && !data.isBefore(inici) && !data.isAfter(fi)) {
                        filtrada.afegir(t);
                    }
                }
            }
        }
        return filtrada;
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
                if (pos == -1 && elements[i] != null && codi.equalsIgnoreCase(elements[i].getCodi())) {
                    pos = i;
                }
            }
            if (pos != -1) {
                for (int j = pos; j < numElements - 1; j++) {
                    elements[j] = elements[j + 1];
                }
                elements[numElements - 1] = null;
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
                if (elements[i] != null) {
                    text = text + " - " + elements[i].toString() + "\n";
                }
            }
        }
        return text;
    }
}