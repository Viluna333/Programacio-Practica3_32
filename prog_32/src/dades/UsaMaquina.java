package dades;

public class UsaMaquina {
public static void main(String[] args) {
        System.out.println("=== 1. CREACIO DE MAQUINES I VALIDACIONS ===");

        ImpressoraFilament mFilament = null;
        ImpressoraResina mResina = null;
        TalladoraLaser mLaser = null;

        try {
            mFilament = new ImpressoraFilament(
                    "M02", "Prusa MK4", "Lab1",
                    250.0, 210.0, 220.0, 1.75
            );
            mResina = new ImpressoraResina(
                    "M01", "Formlabs Form 3+", "Lab2",
                    1000.0, 25.0
            );
            mLaser = new TalladoraLaser(
                    "M03", "Rayjet 50", "Lab1",
                    60.0, 457.0, 305.0
            );
            System.out.println("Maquines creades correctament.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error inesperat creant maquines: " + e.getMessage());
            return;
        }

        // Comprovacio de valors no valids (<= 0) als constructors
        try {
            new ImpressoraFilament("M99", "Test", "Lab1", 0, 200, 200, 1.75);
            System.out.println("AVIS: s'esperava IllegalArgumentException per ampladaMax <= 0");
        } catch (IllegalArgumentException e) {
            System.out.println("OK -> ImpressoraFilament rebutja ampladaMax <= 0");
        }

        try {
            new ImpressoraResina("M98", "Test", "Lab2", -50, 25);
            System.out.println("AVIS: s'esperava IllegalArgumentException per capacitat <= 0");
        } catch (IllegalArgumentException e) {
            System.out.println("OK -> ImpressoraResina rebutja capacitat <= 0");
        }

        try {
            new TalladoraLaser("M97", "Test", "Lab1", 40, 300, 0);
            System.out.println("AVIS: s'esperava IllegalArgumentException per profunditat <= 0");
        } catch (IllegalArgumentException e) {
            System.out.println("OK -> TalladoraLaser rebutja profunditat <= 0");
        }

        System.out.println("\n=== 2. TOSTRING() I AFORMATFITXER() ===");
        Maquina[] maquinesProva = {mFilament, mResina, mLaser};
        for (Maquina m : maquinesProva) {
            System.out.println("toString(): " + m);
            System.out.println("Fitxer  : " + m.aFormatFitxer());
        }

        System.out.println("\n=== 3. CALCUL DE COSTOS I LIMITS ===");
        // Filamento: max 24h, 1.5 EUR/h + 0.05 EUR/g
        System.out.println("Filament (10h, 100g) -> esperat 20.0 | obtingut: "
                + mFilament.CalculaCost(10, 100));
        System.out.println("Filament (30h, 100g) -> esperat -1.0 | obtingut: "
                + mFilament.CalculaCost(30, 100));

        // Resina: max 12h i capacitat maxima del tanc (1000 ml), 2.5 EUR/h + 0.15 EUR/ml
        System.out.println("Resina (5h, 200ml) -> esperat 42.5 | obtingut: "
                + mResina.CalculaCost(5, 200));
        System.out.println("Resina (15h, 200ml) -> esperat -1.0 | obtingut: "
                + mResina.CalculaCost(15, 200));
        System.out.println("Resina (4h, 1500ml) -> esperat -1.0 | obtingut: "
                + mResina.CalculaCost(4, 1500));

        // Laser: max 2h, 15.0 EUR/h
        System.out.println("Laser (1.5h, 0 mat) -> esperat 22.5 | obtingut: "
                + mLaser.CalculaCost(1.5, 0));
        System.out.println("Laser (3h, 0 mat) -> esperat -1.0 | obtingut: "
                + mLaser.CalculaCost(3, 0));

        System.out.println("\n=== 4. PROVES DE LLISTAMAQUINES ===");
        LlistaMaquines llista = new LlistaMaquines(new Maquina[10], 0);
        try {
            llista.afegirMaquina(mFilament); // M02
            llista.afegirMaquina(mResina);   // M01
            llista.afegirMaquina(mLaser);    // M03
            System.out.println("Num maquines a la llista: " + llista.getNumMaquines());

            // Cerca binaria (sense distingir majuscules/minuscules)
            Maquina trobada = llista.buscarMaquina("m01");
            System.out.println("Cerca 'm01': " + (trobada != null ? trobada.getModel() : "null"));
            System.out.println("Cerca 'M99': " + llista.buscarMaquina("M99"));

            // Filtre per tipus
            Maquina[] filaments = llista.obtenirMaquinesPerTipus("FILAMENT");
            System.out.println("Maquines FILAMENT: " + filaments.length);

            // Element repetit
            try {
                llista.afegirMaquina(new ImpressoraResina(
                        "M01", "Repetida", "Lab2", 500, 50
                ));
                System.out.println("AVIS: s'esperava ElementRepetitException");
            } catch (ElementRepetitException e) {
                System.out.println("OK -> ElementRepetitException: " + e.getMessage());
            }

            // Llista plena (capacitat 1)
            LlistaMaquines llistaPetita = new LlistaMaquines(new Maquina[1], 0);
            llistaPetita.afegirMaquina(mLaser);
            try {
                llistaPetita.afegirMaquina(mFilament);
                System.out.println("AVIS: s'esperava LlistaPlenaException");
            } catch (LlistaPlenaException e) {
                System.out.println("OK -> LlistaPlenaException: " + e.getMessage());
            }

        } catch (LlistaPlenaException | ElementRepetitException e) {
            System.out.println("Error inesperat en LlistaMaquines: " + e.getMessage());
        }
    }
}
