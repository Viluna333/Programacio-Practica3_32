package dades;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;


public class LlistaMaquines{
    private Maquina[] maquines;
    private int numMaquines;

    public LlistaMaquines(Maquina[] maquines, int numMaquines){
        this.maquines = maquines;
        this.numMaquines = numMaquines;
    }
    //getter de el numero de elemnts
    public int getNumMaquines(){return numMaquines;}

    public Maquina buscarMaquina(String codi_X){
            if (codi_X == null) {
                throw new IllegalArgumentException("El codi de maquina a buscar es incorrecte.");
            } 
            if(numMaquines <= 0){
                return null;
            }

            int min = 0;
            int max = numMaquines - 1;
            int mig;
            Maquina trobat = null;

            while (min <= max && trobat == null){
                mig = (min + max) / 2;
                int comparacio = (maquines[mig].getCodi().compareToIgnoreCase(codi_X));
                if (comparacio == 0){
                    trobat = maquines[mig];
                } else if (comparacio < 0) {
                    min = mig + 1;
                } else {
                    max = mig - 1;
                }
            }
            return trobat;
        }


    public void afegirMaquina(Maquina maquina_X) throws LlistaPlenaException, ElementRepetitException{
        if (maquina_X == null || maquina_X.getCodi() == null) {
            throw new IllegalArgumentException("La maquina o el seu codi no poden ser null.");
        }
        if (numMaquines >= maquines.length) {
            throw new LlistaPlenaException("No es pot afegir la maquina la llista esta plena.");
        }
        if (buscarMaquina(maquina_X.getCodi()) != null) {
            throw new ElementRepetitException("Ja existeix un element amb aquest codi.");
        }
        
            int i = numMaquines - 1;
            while (i >= 0 && maquines[i] != null && maquines[i].getCodi() != null &&
                    maquines[i].getCodi().compareToIgnoreCase(maquina_X.getCodi()) > 0) {
                maquines[i + 1] = maquines[i];
                i--;
            }

            maquines[i + 1] = maquina_X;
            numMaquines++;
    }

        

    



}