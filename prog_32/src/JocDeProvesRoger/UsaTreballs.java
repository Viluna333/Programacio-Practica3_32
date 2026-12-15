package JocDeProvesRoger;

import java.time.LocalDateTime;
import dades.*;

/**
 * Joc de proves per comprovar Treball i LlistaTreballs.
 */
public class UsaTreballs {

    public static void main(String[] args) {
        System.out.println("--- PROVES DE TREBALL I LLISTA TREBALLS ---\n");

        provarTreballs();
        provarLlista();
        provarConsultesIEspera();
        provarSerialitzacio();
    }

    /**
     * Comprova la creació de treballs i els seus getters.
     */
    public static void provarTreballs() {
        System.out.println("--- 1. Creacio i getters ---");

        Maquina m1 = new ImpressoraFilament("M10", "Filaments Mk3", "Lab1", 250.0, 210.0, 220.0, 1.75);
        Maquina m2 = new ImpressoraResina("M11", "Resina Photon", "Lab2", 1000.0, 25.0);
        Maquina m3 = new TalladoraLaser("M12", "Laserforge Pro", "Lab1", 60.0, 457.0, 305.0);

        Usuari u1 = new Estudiant("magi", "Magi Vidal", "magi@estudiants.urv.cat", "Medicina", 2025);
        Usuari u2 = new Investigador("jpino", "Jeremy Pino", "jeremy@urv.cat", "DEIM", "PROJ-01");
        Usuari u3 = new Empresa("rockstar", "Rockstar Games", "info@rockstargames.com", "B00216677", "Cam Sauter");

        LocalDateTime data = LocalDateTime.of(2026, 12, 14, 10, 30);

        Treball t1 = new Treball("TR01", m1, u1, "filament", data, 2.5, 100.0);
        Treball t2 = new Treball("TR02", m2, u2, "resina", data.plusHours(1), 3.0, 150.0);
        Treball t3 = new Treball("TR03", m3, u3, "cap", data.plusHours(2), 1.0, 0.0);

        System.out.println("T1: " + t1.getCodi() + " | estat: " + t1.getEstat()
                + " | usuari: " + t1.getUsuari().getAlias() + " | maq: " + t1.getMaquina().getCodi());
        System.out.println("T2: " + t2.getCodi() + " | material: " + t2.getMaterial()
                + " | hores: " + t2.getDuradaHores() + " | quantitat: " + t2.getQuantitatMaterial());
        System.out.println("T3: " + t3.getCodi() + " | dataSol: " + t3.getDataSolicitud()
                + " | dataFinal: " + t3.getDataFinal());
        System.out.println();
    }

    /**
     * Comprova afegir, cercar i eliminar treballs a LlistaTreballs.
     */
    public static void provarLlista() {
        System.out.println("--- 2. LlistaTreballs ---");

        LlistaTreballs llista = new LlistaTreballs(2);
        Maquina m1 = new ImpressoraFilament("M10", "Prusa MK4", "Lab1", 250.0, 210.0, 220.0, 1.75);
        Usuari u1 = new Estudiant("magi", "Magi Vidal", "magi@estudiants.urv.cat", "Medicina", 2025);
        LocalDateTime data = LocalDateTime.of(2026, 12, 14, 12, 0);

        // Posem mida 2 per veure que creix quan afegim el tercer
        llista.afegir(new Treball("TR01", m1, u1, "filament", data, 2.0, 50.0));
        llista.afegir(new Treball("TR02", m1, u1, "filament", data.plusMinutes(30), 1.5, 40.0));
        llista.afegir(new Treball("TR03", m1, u1, "filament", data.plusHours(1), 4.0, 90.0));
        llista.afegir(null);

        System.out.println("Elements totals (esperat 3): " + llista.getNElem());

        Treball buscada = llista.cercarPerCodi("TR02");
        System.out.println("Cercar TR02 (esperat TR02): " + (buscada != null ? buscada.getCodi() : "null"));
        System.out.println("Cercar TR99 (esperat null): " + llista.cercarPerCodi("TR99"));

        System.out.println("Esborrar TR01 (esperat true): " + llista.eliminarPerCodi("TR01"));
        System.out.println("Esborrar TR01 de nou (esperat false): " + llista.eliminarPerCodi("TR01"));
        System.out.println("Elements despres d'esborrar (esperat 2): " + llista.getNElem());
    }
    /**
     * Comprova comptadors, hores, cua de màquina i dies d'espera.
     */
    public static void provarConsultesIEspera() {
        System.out.println("--- 3. Comptadors, hores, cua i dies d'espera ---");

        LlistaTreballs llista = new LlistaTreballs();
        Maquina m1 = new ImpressoraFilament("M10", "Prusa MK4", "Lab1", 250.0, 210.0, 220.0, 1.75);
        Maquina m2 = new TalladoraLaser("M12", "Laserforge Pro", "Lab1", 60.0, 457.0, 305.0);
        Usuari u1 = new Estudiant("magi", "Magi Vidal", "magi@estudiants.urv.cat", "Medicina", 2025);

        LocalDateTime dataSol = LocalDateTime.of(2026, 12, 10, 9, 0);
        LocalDateTime dataActual = LocalDateTime.of(2026, 12, 14, 10, 0);

        Treball t1 = new Treball("TR10", m1, u1, "filament", dataSol, 2.0, 50.0);
        Treball t2 = new Treball("TR11", m1, u1, "filament", dataSol.plusHours(1), 3.0, 75.0);
        Treball t3 = new Treball("TR12", m2, u1, "cap", dataSol.plusHours(2), 1.5, 0.0);

        llista.afegir(t1);
        llista.afegir(t2);
        llista.afegir(t3);

        System.out.println("Pendents o en curs magi (esperat 3): " + llista.comptarPendentsOEnCursUsuari("magi"));
        System.out.println("Pendents M10 (esperat 2): " + llista.comptarPendentsMaquina("M10"));
        System.out.println("Hores magi (esperat 6.5): " + llista.calcularHoresUsuari("magi"));
        System.out.println("Temps espera M10 (esperat 5.0): " + llista.calcularTempsEsperaMaquina("M10"));

        Treball seguentM10 = llista.cercarSeguentPendentMaquina("M10");
        String codiSeguent = "null";
        if (seguentM10 != null) {
            codiSeguent = seguentM10.getCodi();
        }
        System.out.println("Seguent pendent M10 (esperat TR10): " + codiSeguent);
        System.out.println("En curs M10 abans d'iniciar (esperat null): " + llista.cercarEnCursMaquina("M10"));
        System.out.println("Dies espera TR10 (esperat 4): " + llista.diesEspera(t1, dataActual));
        System.out.println();
    }
    /**
     * Comprova guardar i carregar la llista amb serialització.
     */
    public static void provarSerialitzacio() {
        System.out.println("--- 4. Serialitzacio (guardarFitxer / carregarFitxer) ---");

        String fitxerProva = "treballs_prova.dat";
        LlistaTreballs original = new LlistaTreballs();
        Maquina m1 = new ImpressoraFilament("M10", "Prusa MK4", "Lab1", 250.0, 210.0, 220.0, 1.75);
        Usuari u1 = new Estudiant("magi", "Magi Vidal", "magi@estudiants.urv.cat", "Medicina", 2025);
        LocalDateTime data = LocalDateTime.of(2026, 12, 14, 14, 0);

        original.afegir(new Treball("TR20", m1, u1, "filament", data, 2.0, 60.0));
        original.afegir(new Treball("TR21", m1, u1, "filament", data.plusHours(1), 1.0, 30.0));

        try {
            original.guardarFitxer(fitxerProva);
            LlistaTreballs carregada = LlistaTreballs.carregarFitxer(fitxerProva);

            System.out.println("Elements originals: " + original.getNElem()
                    + " | carregats: " + carregada.getNElem());

            Treball primer = carregada.getTreball(0);
            if (primer != null) {
                System.out.println("Treball posicio 0 carregat: " + primer.getCodi()
                        + " | maq: " + primer.getCodiMaquina()
                        + " | usuari: " + primer.getAliasUsuari());
            }
        } catch (Exception e) {
            System.out.println("Error en la serialitzacio: " + e.getMessage());
        }
    }
}