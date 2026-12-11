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

    /**
     * Funcio per afegir a un document una maquina en especific
     * 
     * @param maquina_X maquina que es vol afegir al fitxer
     * @throws LlistaPlenaException Una exepcio que es llença quan la llista esta plena
     * @throws ElementRepetitException exepcio que es llença quan intentas afegir un element existent
     */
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

    public void guardarFitxer(String nomFitxer) {
        if(nomFitxer == null){
            throw new IllegalArgumentException("El nom del fitxer es erroni.");
        }

        try (PrintWriter pw = new PrintWriter(new FileWriter(nomFitxer))) {
            for (int i = 0; i < numMaquines; i++) {
                pw.println(maquines[i].aFormatFitxer());
            }
        } catch (IOException e) {
            System.err.println("Error en guardar el fitxer de maquina.");
        }
    }

    public void carregarFitxer(String nomFitxer) throws FileNotFoundException, LlistaPlenaException, ElementRepetitException {
    if (nomFitxer == null || nomFitxer.trim().isEmpty()) {
        throw new IllegalArgumentException("El nom del fitxer es erroni.");
    }

    File fitxer = new File(nomFitxer);
    try (Scanner sc = new Scanner(fitxer)) {
        while (sc.hasNextLine()) {
            String linia = sc.nextLine().trim();
            if (linia.isEmpty()) {
                continue;
            }

            String[] parts = linia.split(";");
            String tipus = parts[0].trim();
            Maquina novaMaquina = null;

            if (("FILAMENT".equalsIgnoreCase(tipus) || "IMPRESSORA_FILAMENT".equalsIgnoreCase(tipus)) && parts.length == 8) {
                novaMaquina = new ImpressoraFilament(
                        parts[1].trim(),
                        parts[2].trim(),
                        parts[3].trim(),
                        Double.parseDouble(parts[4].trim()),
                        Double.parseDouble(parts[5].trim()),
                        Double.parseDouble(parts[6].trim()),
                        Double.parseDouble(parts[7].trim())
                );
            } else if (("RESINA".equalsIgnoreCase(tipus) || "IMPRESSORA_RESINA".equalsIgnoreCase(tipus)) && parts.length == 6) {
                novaMaquina = new ImpressoraResina(
                        parts[1].trim(),
                        parts[2].trim(),
                        parts[3].trim(),
                        Double.parseDouble(parts[4].trim()),
                        Double.parseDouble(parts[5].trim())
                );
            } else if (("LASER".equalsIgnoreCase(tipus) || "TALLADORA_LASER".equalsIgnoreCase(tipus)) && parts.length == 7) {
                novaMaquina = new TalladoraLaser(
                        parts[1].trim(),
                        parts[2].trim(),
                        parts[3].trim(),
                        Double.parseDouble(parts[4].trim()),
                        Double.parseDouble(parts[5].trim()),
                        Double.parseDouble(parts[6].trim())
                );
            } else {
                throw new IllegalArgumentException("Linia amb format invalid al fitxer de maquines: " + linia);
            }

            afegirMaquina(novaMaquina);
        }
    }
}

        

    



}