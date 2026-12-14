package dades;

public class LlistaTreballs {
    /* Atributs de llista */
    private Treball[] llista;
    private int nElem;

    public LlistaTreballs (int mida){
        llista = new Treball[mida];
        nElem = 0;
    }

    public int getNElem(){
        return nElem;
    }
    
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

    public Treball cercarPerCodi(String codi) {
        Treball trobat = null;
        if (codi != null) {
            for (int i = 0; i < nElem; i++) {
                if (trobat == null && codi.equals(llista[i].getCodi())) {
                    trobat = llista[i];
                }
            }
        }
        return trobat;
    }

    public boolean eliminarPerCodi(String codi) {
        boolean eliminat = false;
        if (codi != null) {
            int posicio = -1;
            for (int i = 0; i < nElem; i++) {
                if (posicio == -1 && codi.equals(llista[i].getCodi())) {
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

    public Treball getTreball(int pos) {
    if (pos >= 0 && pos < nElem) {
        return llista[pos];
    }
    return null;
    }

}