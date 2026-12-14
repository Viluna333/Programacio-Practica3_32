package dades;

/**
 * Gestiona el conjunt de treballs del taller mitjançant un array propi de Treball
 */
public class LlistaTreballs {
    /* Atributs de la llista */
    private Treball[] llista;
    private int nElem;

    /**
     * Crea una llista buida de treballs amb la mida inicial indicada. Si la
     * mida és menor o igual a zero, s'assigna una capacitat per defecte de 10.
     *
     * @param mida Capacitat inicial de l'array de treballs.
     */
    public LlistaTreballs(int mida) {
        if (mida <= 0) {
            mida = 10;
        }
        llista = new Treball[mida];
        nElem = 0;
    }

    /**
     * @return Nombre de treballs a la llista.
     */
    public int getNElem() {
        return nElem;
    }

    /**
     * Retorna el treball situat a la posició indicada dins la llista.
     *
     * @param posicio index del treball dins l'array (entre 0 i nElem - 1).
     * @return El treball de la posició indicada, o null si la posició no és vàlida.
     */
    public Treball getTreball(int posicio) {
        Treball resultat = null;
        if (posicio >= 0 && posicio < nElem) {
            resultat = llista[posicio];
        }
        return resultat;
    }

    /**
     * Afegeix un treball a la llista i amplia la capacitat de l'array si cal.
     *
     * @param t Treball que es vol afegir a la llista.
     */
    public void afegir(Treball t) {
        if (t != null) {
            if (nElem == llista.length) {
                Treball[] nova = new Treball[llista.length * 2];
                for (int i = 0; i < nElem; i++) {
                    nova[i] = llista[i];
                }
                llista = nova;
            }
            llista[nElem] = t;
            nElem++;
        }
    }

    /**
     * Cerca un treball a partir del seu codi identificador.
     *
     * @param codi Codi del treball a buscar.
     * @return El treball trobat, o null si no existeix o el codi és null.
     */
    public Treball cercarPerCodi(String codi) {
        Treball trobat = null;
        if (codi != null) {
            for (int i = 0; i < nElem; i++) {
                if (trobat == null && llista[i] != null && codi.equalsIgnoreCase(llista[i].getCodi())) {
                    trobat = llista[i];
                }
            }
        }
        return trobat;
    }

    /**
     * Compta quants treballs té un usuari en estat "pendent" o "en curs" per
     * comprovar el seu límit màxim permès.
     *
     * @param aliasUsuari Àlies de l'usuari del qual es volen comptar els treballs.
     * @return Nombre de treballs pendents o en curs de l'usuari.
     */
    public int comptarPendentsOEnCursUsuari(String aliasUsuari) {
        int comptador = 0;
        if (aliasUsuari != null) {
            for (int i = 0; i < nElem; i++) {
                Treball actual = llista[i];
                if (actual != null && actual.getUsuari() != null
                        && aliasUsuari.equalsIgnoreCase(actual.getUsuari().getAlias())) {
                    String estat = actual.getEstat();
                    if ("pendent".equalsIgnoreCase(estat) || "en curs".equalsIgnoreCase(estat)) {
                        comptador++;
                    }
                }
            }
        }
        return comptador;
    }

    /**
     * Cerca el treball que actualment està "en curs" en una màquina determinada.
     *
     * @param codiMaquina Codi identificador de la màquina.
     * @return El treball en curs de la màquina, o null si no n'hi ha cap.
     */
    public Treball cercarEnCursMaquina(String codiMaquina) {
        Treball enCurs = null;
        if (codiMaquina != null) {
            for (int i = 0; i < nElem; i++) {
                Treball actual = llista[i];
                if (enCurs == null && actual != null && actual.getMaquina() != null
                        && codiMaquina.equalsIgnoreCase(actual.getMaquina().getCodi())
                        && "en curs".equalsIgnoreCase(actual.getEstat())) {
                    enCurs = actual;
                }
            }
        }
        return enCurs;
    }

    /**
     * Cerca el primer treball "pendent" d'una màquina (per ordre a la llista /
     * sol·licitud).
     *
     * @param codiMaquina Codi identificador de la màquina.
     * @return El següent treball pendent de la màquina, o null si no n'hi ha cap.
     */
    public Treball cercarSeguentPendentMaquina(String codiMaquina) {
        Treball seguent = null;
        if (codiMaquina != null) {
            for (int i = 0; i < nElem; i++) {
                Treball actual = llista[i];
                if (seguent == null && actual != null && actual.getMaquina() != null
                        && codiMaquina.equalsIgnoreCase(actual.getMaquina().getCodi())
                        && "pendent".equalsIgnoreCase(actual.getEstat())) {
                    seguent = actual;
                }
            }
        }
        return seguent;
    }

    /**
     * Elimina de la llista el treball amb el codi indicat i desplaça els
     * elements següents per no deixar forats.
     *
     * @param codi Codi del treball que es vol eliminar.
     * @return true si s'ha eliminat el treball; false en cas contrari.
     */
    public boolean eliminarPerCodi(String codi) {
        boolean eliminat = false;
        if (codi != null) {
            int posicio = -1;
            for (int i = 0; i < nElem; i++) {
                if (posicio == -1 && llista[i] != null && codi.equalsIgnoreCase(llista[i].getCodi())) {
                    posicio = i;
                }
            }
            if (posicio != -1) {
                for (int j = posicio; j < nElem - 1; j++) {
                    llista[j] = llista[j + 1];
                }
                llista[nElem - 1] = null;
                nElem--;
                eliminat = true;
            }
        }
        return eliminat;
    }
}