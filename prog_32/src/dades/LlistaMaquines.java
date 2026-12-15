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
        if(numMaquines < 0 || maquines == null || numMaquines > maquines.length){
            throw new IllegalArgumentException("Valor d'arguments erronis.");
        }

        this.maquines = maquines;
        this.numMaquines = numMaquines;
    }
    /**
     * Buscar una maquina de la llista amb la  posicio
     * 
     * @param posicio posicio del array a buscar
     * @return la maquina ubicada a la posicio
     */
    public Maquina getMaquina(int posicio) {
        Maquina maquina = null;
        if (posicio >= 0 && posicio < numMaquines) {
            maquina = maquines[posicio];
        }
        return maquina;
    }
    //getter de el numero de elemnts
    public int getNumMaquines(){return numMaquines;}
    /**
     * Metode que busca una maquina per el seu metode.
     * 
     * @param codi_X codi que es busca 
     * @return retorna la maquina 
     */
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
                if(maquines[mig] == null){
                    throw new NullPointerException("La maquina en mig es null.");
                }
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
    /**
     * Guarda el fitxer amb les maquinas de la taula
     * 
     * @param nomFitxer el nom del fitxer on volem guardar
     */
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

    /**
     * carregar un fitxer carregan segons el tipus els
     * 
     * @param nomFitxer Fitxer que es vol carregar
     * @throws FileNotFoundException es llança si no es troba una exepcio
     * @throws LlistaPlenaException es llença a afegirMaquina
     * @throws ElementRepetitException es llença a afegirMaquina
     */
    public void carregarFitxer(String nomFitxer) throws FileNotFoundException, LlistaPlenaException, ElementRepetitException {
        if (nomFitxer == null || nomFitxer.isEmpty()) {
            throw new IllegalArgumentException("El nom del fitxer es erroni.");
        }

        File fitxer = new File(nomFitxer);
        try (Scanner fileScanner = new Scanner(fitxer)) {
            while (fileScanner.hasNextLine()) {
                String linia = fileScanner.nextLine().trim();


                String[] camps = linia.split(";");
                String tipus = camps[0];
                String codi = camps[1];
                String model = camps[2];
                String laboratori = camps[3];
                if(camps.length < 6 || linia.isEmpty()){
                    throw new ArrayIndexOutOfBoundsException("La linia no te els camps nesesaris o esta buida."); 
                }

                Maquina novaMaquina = null;
                try{
                    if ("FILAMENT".equalsIgnoreCase(tipus)) {
                        double ampladaMax = Double.parseDouble(camps[4]);
                        double profunditatMax = Double.parseDouble(camps[5]);
                        double alcadaMax = Double.parseDouble(camps[6]);   
                        double diametre = Double.parseDouble(camps[7]); 
            
                        novaMaquina = new ImpressoraFilament(codi, model, laboratori, ampladaMax, profunditatMax, alcadaMax, diametre);
                    } else if ("RESINA".equalsIgnoreCase(tipus)) {
                        double capacitat_tanc_ml = Double.parseDouble(camps[4]);
                        double resolucio_micres = Double.parseDouble(camps[5]);
                        
                        novaMaquina = new ImpressoraResina(codi, model, laboratori, capacitat_tanc_ml, resolucio_micres);
                    } else if ("LASER".equalsIgnoreCase(tipus) ) {
                        double potencia_W = Double.parseDouble(camps[4]);
                        double amplada_treball = Double.parseDouble(camps[5]);
                        double profunditat_treball = Double.parseDouble(camps[6]);

                        novaMaquina = new TalladoraLaser(codi, model, laboratori, potencia_W, amplada_treball, profunditat_treball);
                        
                    }
                } catch (IllegalArgumentException e) {
                    System.err.println("Linia amb format invalid: " + linia);
                }
                if (novaMaquina != null) {
                    afegirMaquina(novaMaquina);
                }  
                
            }
        } 
    }

    /**
     * Retorna una llista de totes les maquines del mateix tipus 
     * 
     * @param tipus el tipus comu que han de tindre totes les maquines de la llista
     * @return llista amb maquines del mateix tipus 
     */
    public Maquina[] obtenirMaquinesPerTipus(String tipus) {
        if(tipus == null){
            throw new IllegalArgumentException("El tipus es erroni.");
        }
        int comptador = 0;

        for (int i = 0; i < numMaquines; i++) {
            if (compleixTipus(maquines[i], tipus)) {
                comptador++;
            }
        }

        Maquina[] resultat = new Maquina[comptador];
        int index = 0;
        for (int i = 0; i < numMaquines; i++) {
            if (compleixTipus(maquines[i], tipus)) {
                resultat[index] = maquines[i];
                index++;
            }
        }

    return resultat;
    }

    /**
     * Metode auxiliar per comparar el tipus
     * 
     * @param maquina la maquina a la qual volem comparar el tipus
     * @param tipus el tipus que ens interesa obtenir
     * @return si el tips de la maquina i el tipus coincideixen, retorna true
     */
    private boolean compleixTipus(Maquina maquina, String tipus) {
        boolean coincideix = false;

        if (tipus.equalsIgnoreCase("FILAMENT") && maquina instanceof ImpressoraFilament) {
            coincideix = true;
        } else if (tipus.equalsIgnoreCase("RESINA") && maquina instanceof ImpressoraResina) {
            coincideix = true;
        } else if (tipus.equalsIgnoreCase("LASER") && maquina instanceof TalladoraLaser) {
            coincideix = true;
        }

        return coincideix;
    }
    /**
     *Retorna una llista de totes les maquines del mateix tipus 
     * 
     * @param Laboratori el laboratori del qual volem les maquines
     * @return una llista del laboratori 
     */
     public Maquina[] obtenirMaquinesPerLaboratori(String Laboratori) {
        if(Laboratori == null){
            throw new IllegalArgumentException("El laboratori es erroni.");
        }
        int comptador = 0;

        for (int i = 0; i < numMaquines; i++) {
            if ((maquines[i].getLaboratori().equalsIgnoreCase(Laboratori))) {
                comptador++;
            }
        }
        Maquina[] resultat = new Maquina[comptador];
        int index = 0;
        for (int i = 0; i < numMaquines; i++) {
            if ((maquines[i].getLaboratori().equalsIgnoreCase(Laboratori))) {
                resultat[index] = maquines[i];
                index++;
            }
        }

    return resultat;
    }

    /**
     * donan un codi borra la maquina de la llista
     * 
     * @param codi_X codi de la maquina a borrar
     */
    public void borrarMaquina(String codi_X){
        if (codi_X  == null) {
            throw new IllegalArgumentException("El argument codi es erroni.");
        }
        
        boolean trobat = false;
        int min = 0;
        int max = numMaquines - 1;
        int mig = 0;
        while (min <= max && !(trobat)){
            mig = (min + max) / 2;
            if(maquines[mig] == null){
                throw new NullPointerException("La maquina en mig es null.");
            }
            int comparacio = (maquines[mig].getCodi().compareToIgnoreCase(codi_X));
            if (comparacio == 0){
                trobat = true;
            } else if (comparacio < 0) {
                min = mig + 1;
            } else {
                max = mig - 1;
            }
        }
        if(trobat){
            for(int i = mig; i < numMaquines - 1; i++){
               maquines[i] = maquines[i + 1];
            }
        maquines[numMaquines - 1] = null;
        numMaquines--;
        } 

    }

    /**
     * Retorna un text amb la informació de totes les màquines que corresponen al tipus indicat.
     *
     * @param tipus tipus de màquina a filtrar
     * @return una cadena amb les màquines trobades, o un missatge si el tipus no és vàlid o no n'hi ha cap
     */
    
    public String llistarPerTipus(String tipus) {
        if (tipus == null) {
            return "Tipus de màquina no vàlid.";
        }

        String tipusNet = tipus.trim();
        if (!tipusNet.equalsIgnoreCase("Filament")
                && !tipusNet.equalsIgnoreCase("Resina")
                && !tipusNet.equalsIgnoreCase("Laser")) {
            return "Tipus de màquina no vàlid.";
        }

        String resultat = "";
        int comptador = 0;

        for (int i = 0; i < numMaquines; i++) {
            Maquina m = maquines[i];
            if (m != null) {
                boolean coincideix = (tipusNet.equalsIgnoreCase("Filament") && m instanceof ImpressoraFilament)
                        || (tipusNet.equalsIgnoreCase("Resina") && m instanceof ImpressoraResina)
                        || (tipusNet.equalsIgnoreCase("Laser") && m instanceof TalladoraLaser);

                if (coincideix) {
                    resultat += m.toString() + "\n";
                    comptador++;
                }
            }
        }

        if (comptador == 0) {
            return "No hi ha màquines del tipus " + tipus + ".";
        }

        return resultat;
    }


    /**
     * Metode per obtenir totes les maquines de la llista
     * 
     * @return Array amb totes les maquines
     */
    public Maquina[] obtenirTotesMaquineMaquinas() {
        Maquina[] totes = new Maquina[numMaquines];
        for (int i = 0; i < numMaquines; i++) {
            totes[i] = maquines[i];
        }
        return totes;
    }


}