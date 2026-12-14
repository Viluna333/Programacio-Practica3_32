package JocDeProvesAlvaro;

import java.io.FileNotFoundException;

import dades.ElementRepetitException;
import dades.ImpressoraFilament;
import dades.ImpressoraResina;
import dades.LlistaMaquines;
import dades.LlistaPlenaException;
import dades.Maquina;
import dades.TalladoraLaser;

public class UsaMaquina {
    public static void main(String[] args) {
        Maquina[] taula = new Maquina[50];
        LlistaMaquines llista = new LlistaMaquines(taula, 0);

        System.out.println("    >>> Codi de prova per als metodes de Maquina i LlistaMaquines <<<\n");

        carregemFitxer(llista);
        creemMaquines();
        provemFormatsICosts();
        provemOperacionsLlista(llista);
        provemPersistenciaIFitxerInexistent(llista);
    }



    public static void creemMaquines() {
        System.out.println("--> 1. Creem maquines i les validem (constructores i excepcions).");
        System.out.println("\n->Probem els constructors.");
        try {
            ImpressoraFilament mFilament = new ImpressoraFilament("M10", "Bambu417", "Lab1",
                    250.0, 210.0, 220.0, 1.75);
            ImpressoraResina mResina = new ImpressoraResina("M11", "Elegoo741", "Lab2",
                    1000.0, 25.0);
            TalladoraLaser mLaser = new TalladoraLaser("M12", "Creality835", "Lab1",
                    60.0, 457.0, 305.0);
            System.out.println("OK -> Maquines creades correctament: "
                    + mFilament.getModel() + ", " + mResina.getModel() + ", " + mLaser.getModel());
        } catch (IllegalArgumentException e) {
            System.out.println("ERROR -> Error inesperat creant maquines: " + e.getMessage());
        }

        // Comprovacio de valors no valids (<= 0) o nulls als constructors
        System.out.println("\n->Fiquem a proba els contsructors");
        try {
            new ImpressoraFilament("M65", "Bambu102", "Lab1", 0, 200, 200, 1.75);
            System.out.println("AVIS -> S'esperava IllegalArgumentException per ampladaMax <= 0");
        } catch (IllegalArgumentException e1) {
            System.out.println("OK -> ImpressoraFilament rebutja ampladaMax <= 0");
        }

        try {
            new ImpressoraFilament("M66", "Creality214", "Lab1", 250.0, 0, 200, 1.75);
            System.out.println("AVIS -> S'esperava IllegalArgumentException per profunditatMax <= 0");
        } catch (IllegalArgumentException e2) {
            System.out.println("OK -> ImpressoraFilament rebutja profunditatMax <= 0");
        }

        try {
            new ImpressoraFilament("M67", "Bambu908", "Lab1", 250.0, 200, -12, 1.75);
            System.out.println("AVIS -> S'esperava IllegalArgumentException per alcadaMax <= 0");
        } catch (IllegalArgumentException e3) {
            System.out.println("OK -> ImpressoraFilament rebutja alcadaMax <= 0");
        }

        try {
            new ImpressoraFilament("M68", "Creality553", "Lab1", 250.0, 200, 200, -2);
            System.out.println("AVIS -> S'esperava IllegalArgumentException per diametre <= 0");
        } catch (IllegalArgumentException e4) {
            System.out.println("OK -> ImpressoraFilament rebutja diametre <= 0");
        }

        try {
            new ImpressoraResina("M69", "Elegoo390", "Lab2", -50, 25);
            System.out.println("AVIS -> S'esperava IllegalArgumentException per capacitat <= 0");
        } catch (IllegalArgumentException e5) {
            System.out.println("OK -> ImpressoraResina rebutja capacitat <= 0");
        }

        try {
            new ImpressoraResina("M70", "Elegoo612", "Lab2", 500, 0);
            System.out.println("AVIS -> S'esperava IllegalArgumentException per resolucio <= 0");
        } catch (IllegalArgumentException e6) {
            System.out.println("OK -> ImpressoraResina rebutja resolucio <= 0");
        }

        try {
            new TalladoraLaser("M71", "Creality479", "Lab1", -10, 300, 200);
            System.out.println("AVIS -> S'esperava IllegalArgumentException per potencia <= 0");
        } catch (IllegalArgumentException e7) {
            System.out.println("OK -> TalladoraLaser rebutja potencia <= 0");
        }

        try {
            new TalladoraLaser("M72", "Bambu831", "Lab1", 40, 300, 0);
            System.out.println("AVIS -> S'esperava IllegalArgumentException per profunditat <= 0");
        } catch (IllegalArgumentException e8) {
            System.out.println("OK -> TalladoraLaser rebutja profunditat <= 0");
        }

        try {
            new TalladoraLaser(null, "Bambu119", "Lab1", 40, 300, 200);
            System.out.println("AVIS -> S'esperava IllegalArgumentException per codi null");
        } catch (IllegalArgumentException e9) {
            System.out.println("OK -> Maquina rebutja codi null");
        }

        try {
            new TalladoraLaser("M73", null, "Lab1", 40, 300, 200);
            System.out.println("AVIS -> S'esperava IllegalArgumentException per model null");
        } catch (IllegalArgumentException e10) {
            System.out.println("OK -> Maquina rebutja model null");
        }

        try {
            new ImpressoraFilament("M74", "Elegoo482", null, 250.0, 210.0, 220.0, 1.75);
            System.out.println("AVIS -> S'esperava IllegalArgumentException per laboratori null");
        } catch (IllegalArgumentException e11) {
            System.out.println("OK -> Maquina rebutja laboratori null");
        }
       
    }

    public static void provemFormatsICosts() {
        System.out.println("\n--> 2. Provem toString(), aFormatFitxer(), getters i calcul de costos.");
        System.out.println("\n->Provem els toString() i el aFormatFitxer().");
        ImpressoraFilament mFilament = new ImpressoraFilament("M10", "Bambu417", "Lab1",
                250.0, 210.0, 220.0, 1.75);
        ImpressoraResina mResina = new ImpressoraResina("M11", "Elegoo741", "Lab2",
                1000.0, 25.0);
        TalladoraLaser mLaser = new TalladoraLaser("M12", "Creality835", "Lab1",
                60.0, 457.0, 305.0);

        Maquina[] mostres = {mFilament, mResina, mLaser};
        for (Maquina m : mostres) {
            System.out.println("toString(): " + m);
            System.out.println("aFormatFitxer(): " + m.aFormatFitxer());
        }

        //Proves de getters especifics
        System.out.println("\n->Provem els getters.");
        System.out.println("Getters "+ mFilament.getTipus()+" -> Codi=" + mFilament.getCodi() + " Model=" + mFilament.getModel() + " Laboratori=" + mFilament.getLaboratori() + "amplada=" + mFilament.getampladaMax()
                + ", prof=" + mFilament.getprofunditatMax()
                + ", alcada=" + mFilament.getalcadaMax()
                + ", diam=" + mFilament.getdiametre());
        System.out.println("Getters "+ mResina.getTipus() + " -> Codi=" + mResina.getCodi() + " Model="  + mResina.getModel() + " Laboratori="  + mResina.getLaboratori() + " Laboratori=" + "capacitat tanc ml=" + mResina.getcapacitat_tanc_ml()
                + ", resolucio en micres=" + mResina.getresolucio_micres());
        System.out.println("Getters "+ mLaser.getTipus() + " -> Codi=" + mLaser.getCodi() + " Model=" + mLaser.getModel() + " Laboratori="  + mLaser.getLaboratori()  + " Laboratori=" +  "potencia en Watts=" + mLaser.getpotencia_W()
                + ", amplada del treball=" + mLaser.getamplada_treball()
                + ", profunditat treball=" + mLaser.getprofunditat_treball());

        //Proves de calcul de cost (casos valids i fora de limit)
        System.out.println("\n->Probem els calculs de costos i les seves limitacions.");
        System.out.println("Filament (10h, 100g)  -> esperat 20.0 | obtingut: " + mFilament.CalculaCost(10, 100));
        System.out.println("Filament (24h, 50g)   -> esperat 38.5 | obtingut: " + mFilament.CalculaCost(24, 50));
        System.out.println("Filament (25h, 100g)  -> esperat -1.0 | obtingut: " + mFilament.CalculaCost(25, 100));

        System.out.println("Resina (5h, 200ml)    -> esperat 42.5 | obtingut: " + mResina.CalculaCost(5, 200));
        System.out.println("Resina (12h, 1000ml)  -> esperat 180.0| obtingut: " + mResina.CalculaCost(12, 1000));
        System.out.println("Resina (13h, 200ml)   -> esperat -1.0 | obtingut: " + mResina.CalculaCost(13, 200));
        System.out.println("Resina (4h, 1200ml)   -> esperat -1.0 | obtingut: " + mResina.CalculaCost(4, 1200));

        System.out.println("Laser (1.5h, 0 mat)   -> esperat 22.5 | obtingut: " + mLaser.CalculaCost(1.5, 0));
        System.out.println("Laser (2.0h, 99 mat)  -> esperat 30.0 | obtingut: " + mLaser.CalculaCost(2.0, 99));//ignora el 99
        System.out.println("Laser (2.5h, 0 mat)   -> esperat -1.0 | obtingut: " + mLaser.CalculaCost(2.5, 0));
    }

    public static void provemOperacionsLlista(LlistaMaquines llista) {
        System.out.println("\n-> 3. Provem cerca, filtres, insercio ordenada, esborrat i excepcions de LlistaMaquines.");

        //Cerca binaria (indiferent a majuscules/minuscules)
        System.out.println("\n->Probem la busqueda de maquines.");
        Maquina trobada = llista.buscarMaquina("m01");
        if (trobada != null) {
            System.out.println("Cerca 'm01' (existent): " + trobada);
        } else {
            System.out.println("Cerca 'm01' (no trobada / null)");
        }
        Maquina noTrobada = llista.buscarMaquina("M99");
        System.out.println("Cerca 'M99' (inexistent): " + noTrobada);

        //Filtres per tipus
        System.out.println("\n->Probem els filtres per tipus de maquinas.");
        System.out.println("Total FILAMENT, numero de instancies: " + llista.obtenirMaquinesPerTipus("FILAMENT").length);
        System.out.println("Total RESINA, numero de instancies: " + llista.obtenirMaquinesPerTipus("RESINA").length);
        System.out.println("Total LASER, numero de instancies: " + llista.obtenirMaquinesPerTipus("LASER").length);

        //Filtre per laboratori (utilitzem new String per comprovar l'Strings)
        System.out.println("\n->Probem els filtres per laboratoris de maquinas.");
        System.out.println("Total al Lab1, numero de instancies: " + llista.obtenirMaquinesPerLaboratori(new String("Lab1")).length);
        System.out.println("Total al Lab2, numero de instancies: " + llista.obtenirMaquinesPerLaboratori(new String("Lab2")).length);

        //Afegir noves maquines
        System.out.println("\n->Afegim maquines.");
        try {
            llista.afegirMaquina(new ImpressoraFilament("M10", "Bambu642", "Lab1", 256.0, 256.0, 256.0, 1.75));
            llista.afegirMaquina(new ImpressoraResina("M11", "Elegoo318", "Lab2", 800.0, 22.0));
            llista.afegirMaquina(new TalladoraLaser("M12", "Creality794", "Lab3", 50.0, 400.0, 400.0));
            System.out.println("OK -> Despres d'afegir M10, M11 i M12, total maquines: " + llista.getNumMaquines());
        } catch (ElementRepetitException e) {
            System.out.println("ERROR -> Error inesperat afegint maquines noves: " + e.getMessage());
        } catch(LlistaPlenaException e){
            System.out.println("ERROR -> Error inesperat afegint maquines noves: " + e.getMessage());
        }

        //Prova d'ElementRepetitException
        System.out.println("\n->Probem les excepcions creades.");
        try {
            llista.afegirMaquina(new ImpressoraFilament("M10", "Bambu111", "Lab1", 200, 200, 200, 1.75));
            System.out.println("AVIS -> S'esperava ElementRepetitException per codi M10 repetit");
        } catch (ElementRepetitException e) {
            System.out.println("OK -> ElementRepetitException capturada: " + e.getMessage());
        } catch (LlistaPlenaException e) {
            System.out.println("ERROR -> Excepcio inesperada: " + e.getMessage());
        }

        //Prova de LlistaPlenaException amb una llista
        
        try {
            LlistaMaquines llistaPetita = new LlistaMaquines(new Maquina[2], 0);
            llistaPetita.afegirMaquina(new TalladoraLaser("M20", "Creality105", "Lab1", 40, 300, 300));
            llistaPetita.afegirMaquina(new ImpressoraResina("M21", "Elegoo882", "Lab2", 500, 50));
            llistaPetita.afegirMaquina(new ImpressoraFilament("M22", "Bambu309", "Lab3", 220, 220, 250, 1.75));
            System.out.println("AVIS -> S'esperava LlistaPlenaException");
        } catch (LlistaPlenaException e) {
            System.out.println("OK -> LlistaPlenaException capturada: " + e.getMessage());
        } catch (ElementRepetitException e) {
            System.out.println("ERROR -> Excepcio inesperada: " + e.getMessage());
        }

        //Esborrar maquina existent i inexistent 
        //Borrem tot per tornar a probar
        System.out.println("\n->Probem a borrar elements.");
        int abans = llista.getNumMaquines();
        llista.borrarMaquina("M10");
        System.out.println("Esborrat 'M10' -> abans: " + abans + ", ara: " + llista.getNumMaquines()
                + ", cerca M10: " + llista.buscarMaquina("M10"));
        llista.borrarMaquina("M11");
        System.out.println("Esborrat 'M11' -> abans: " + abans + ", ara: " + llista.getNumMaquines()
                + ", cerca M11: " + llista.buscarMaquina("M11"));
                llista.borrarMaquina("M12");
        System.out.println("Esborrat 'M12' -> abans: " + abans + ", ara: " + llista.getNumMaquines()
                + ", cerca M12: " + llista.buscarMaquina("M12"));
        llista.borrarMaquina("M99");
        System.out.println("Esborrat 'M99' (inexistent) -> total es mante en: " + llista.getNumMaquines());
        System.out.println("Total de elements " + llista.getNumMaquines());
        System.out.println();
    }
    public static void carregemFitxer(LlistaMaquines llista) {
        System.out.println("-->Carreguem les dades des del document de prova.");
        String ruta = "fitxers/maquines_test.txt";

        try {
            llista.carregarFitxer(ruta);
            System.out.println("OK -> Maquines carregades des de " + ruta + ", numero de linies: " + llista.getNumMaquines());
        } catch (FileNotFoundException e) {
            System.err.println("ERROR -> No s'ha trobat el fitxer: " + e.getMessage());
        } catch (LlistaPlenaException | ElementRepetitException e) {
            System.err.println("ERROR -> Error en afegir maquines des del fitxer: " + e.getMessage());
        }
        System.out.println();
    }

    public static void provemPersistenciaIFitxerInexistent(LlistaMaquines llista) {
        System.out.println("-> 4. Provem guardarFitxer, recarregar i fitxer inexistent.");

        String fitxerSortida = "fitxers/maquines_test.txt";
    

        llista.guardarFitxer(fitxerSortida);
        System.out.println("OK -> Fitxer guardat a: " + fitxerSortida);

        //Recarreguem en una llista nova per verificar que guardarFitxer + carregarFitxer son compatibles
        LlistaMaquines llistaRecarregada = new LlistaMaquines(new Maquina[50], 0);
        try {
            llistaRecarregada.carregarFitxer(fitxerSortida);
            System.out.println("OK -> Maquines recarregades des de sortida: " + llistaRecarregada.getNumMaquines()
                    + " (esperat: " + llista.getNumMaquines() + ")");
        } catch (Exception e) {
            System.out.println("ERROR -> Error recarregant el fitxer guardat: " + e.getMessage());
        }

        try {
            llistaRecarregada.carregarFitxer("fitxer_no_existeix.txt");
            System.out.println("S'esperava FileNotFoundException");
        } catch (FileNotFoundException e) {
           System.out.println("OK -> FileNotFoundException capturada correctament per fitxer inexistent: " + e.getMessage());
        } catch (LlistaPlenaException | ElementRepetitException e) {
            System.out.println("ERROR -> Excepcio inesperada: " + e.getMessage());
        }
    }
}
