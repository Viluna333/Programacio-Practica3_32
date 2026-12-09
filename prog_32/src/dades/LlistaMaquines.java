package dades;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;


public class LlistaMaquines{
    private Maquines[] maquines;
    private int numMaquines;

    public LlistaMaquines(Maquines[] maquina, int numMaquines){
        this.maquines = maquines;
        this.numMaquines = numMaquines;
    }
    
    public Maquina buscarMaquina(String codi_X){
            int min = 0;
            int max = numMaquines - 1;
            int mig;
            Maquina trobat = null;

            while (min <= max && trobat == null){
                mig = (min + max) / 2;
                int comparacio = (maquines[mig].getCodi().compareToIgnoreCase(codi_X));
                if (comparacio == 0){
                    trobat = usuaris[mig];
                } else if (comparacio < 0) {
                    min = mig + 1;
                } else {
                    max = mig - 1;
                }
            }

            return trobat;
        }


    public void afegirMaquina(Maquina maquina_X) {
        
        if (numUsuaris < maquines.length && buscarMaquina(maquina_X.getCodi()) == null) {
            int i = numMaquines - 1;

            while (i >= 0 && maquines[i].getCodi().compareToIgnoreCase(maquina_X.getCodi()) > 0) {
                maquines[i + 1] = maquines[i];
                i--;
            }

            maquines[i + 1] = maquina_X;
            numMaquines++;
        }
        
    }

        

    



}