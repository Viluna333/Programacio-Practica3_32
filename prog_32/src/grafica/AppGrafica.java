package grafica;

import java.time.LocalDateTime;
import javax.swing.SwingUtilities;
import dades.*;

/**
 * Punt d'entrada de l'aplicació amb interfície gràfica SWING.
 */
public class AppGrafica {
    public static void main(String[] args) {
        LlistaUsuaris llistaUsuaris = new LlistaUsuaris(50);
        LlistaMaquines llistaMaquines = new LlistaMaquines(new Maquina[50], 0);
        LlistaTreballs llistaTreballs = new LlistaTreballs(50);

        // 1. Intentem carregar des dels fitxers
        try {
            llistaUsuaris.carregarFitxer("fitxers/usuaris.txt");
            llistaMaquines.carregarFitxer("fitxers/maquines.txt");
        } catch (Exception e) {
            System.out.println("Avís carregant fitxers inicials: " + e.getMessage());
        }

        // 2. Si encara no hi ha fitxer de màquines/treballs al repo, carreguem dades de mostra perquè es vegi la graella
        if (llistaMaquines.getNumMaquines() == 0) {
            try {
                Maquina m1 = new ImpressoraFilament("M01", "Prusa MK4", "Lab1", 250, 210, 220, 1.75);
                Maquina m2 = new ImpressoraResina("M02", "Formlabs 3+", "Lab2", 1000, 25);
                Maquina m3 = new TalladoraLaser("M03", "Rayjet 50", "Lab1", 60, 457, 305);
                Maquina m4 = new ImpressoraFilament("M04", "Bambu Lab X1C", "Lab3", 256, 256, 256, 1.75);

                llistaMaquines.afegirMaquina(m1);
                llistaMaquines.afegirMaquina(m2);
                llistaMaquines.afegirMaquina(m3);
                llistaMaquines.afegirMaquina(m4);

                Usuari u1 = llistaUsuaris.getNumUsuaris() > 0 ? llistaUsuaris.getUsuari(0)
                        : new Estudiant("arnau", "Arnau Sellwood", "arnau@urv.cat", "Informatica", 2025);

                Treball t1 = new Treball("T01", m1, u1, "PLA", LocalDateTime.now(), 2.5, 50);
                Treball t2 = new Treball("T02", m1, u1, "PETG", LocalDateTime.now(), 4.0, 120);
                Treball t3 = new Treball("T03", m3, u1, "Fusta", LocalDateTime.now(), 1.0, 0);

                llistaTreballs.afegir(t1);
                llistaTreballs.afegir(t2);
                llistaTreballs.afegir(t3);
            } catch (Exception e) {
                System.err.println("Error inicialitzant dades de mostra: " + e.getMessage());
            }
        }

        // 3. Llancem la finestra gràfica al fil de Swing
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                FinestraTaller finestra = new FinestraTaller(llistaMaquines, llistaTreballs);
                finestra.setVisible(true);
            }
        });
    }
}