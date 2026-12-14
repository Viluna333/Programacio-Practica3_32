package grafica;

import java.time.LocalDateTime;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import dades.*;

/**
 * Punt d'entrada de l'aplicació amb interfície gràfica SWING.
 */
public class AppGrafica {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Si falla, Swing fa servir el tema per defecte
        }

        LlistaUsuaris llistaUsuaris = new LlistaUsuaris(50);
        LlistaMaquines llistaMaquines = new LlistaMaquines(new Maquina[50], 0);
        LlistaTreballs llistaTreballs = new LlistaTreballs(50);

        // 1. Carreguem usuaris des del fitxer real
        try {
            llistaUsuaris.carregarFitxer("fitxers/usuaris.txt");
        } catch (Exception e) {
            System.err.println("Avís carregant usuaris.txt: " + e.getMessage());
        }

        // 2. Carreguem màquines (primer provem maquines.txt i, si és buit, maquines_test.txt)
        try {
            llistaMaquines.carregarFitxer("fitxers/maquines.txt");
            if (llistaMaquines.getNumMaquines() == 0) {
                llistaMaquines.carregarFitxer("fitxers/maquines_test.txt");
            }
        } catch (Exception e) {
            System.err.println("Avís carregant màquines: " + e.getMessage());
        }

        // 3. Si encara no hi hagués cap fitxer, creem dades de seguretat
        if (llistaMaquines.getNumMaquines() == 0) {
            try {
                llistaMaquines.afegirMaquina(new ImpressoraFilament("M01", "Prusa MK4", "Lab1", 250, 210, 220, 1.75));
                llistaMaquines.afegirMaquina(new ImpressoraResina("M02", "Formlabs 3+", "Lab2", 1000, 25));
                llistaMaquines.afegirMaquina(new TalladoraLaser("M03", "Rayjet 50", "Lab3", 60, 457, 305));
            } catch (Exception e) {
                System.err.println("Error creant màquines de mostra: " + e.getMessage());
            }
        }

        // 4. Generem treballs pendents associats a les màquines i usuaris carregats
        inicialitzarTreballsDeProva(llistaMaquines, llistaUsuaris, llistaTreballs);

        // 5. Llancem la finestra gràfica al fil d'esdeveniments de Swing
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                FinestraTaller finestra = new FinestraTaller(llistaMaquines, llistaTreballs);
                finestra.setVisible(true);
            }
        });
    }

    /**
     * Genera treballs sobre les màquines carregades perquè la interfície gràfica
     * mostri cues reals i càlculs de temps d'espera.
     */
    private static void inicialitzarTreballsDeProva(LlistaMaquines maquines, LlistaUsuaris usuaris, LlistaTreballs treballs) {
        if (maquines.getNumMaquines() == 0) {
            return;
        }

        Usuari u1 = usuaris.getNumUsuaris() > 0 ? usuaris.getUsuari(0)
                : new Estudiant("arnau", "Arnau Sellwood", "arnau@urv.cat", "Enginyeria Informatica", 2025);
        Usuari u2 = usuaris.getNumUsuaris() > 1 ? usuaris.getUsuari(1)
                : new Investigador("mserra", "Marta Serra", "marta@urv.cat", "DEIM", "PROJ-01");
        Usuari u3 = usuaris.getNumUsuaris() > 2 ? usuaris.getUsuari(2)
                : new Empresa("techsol", "Tech Solutions SL", "info@techsol.com", "B12345678", "Joan Garcia");

        Maquina m0 = maquines.getMaquina(0);
        treballs.afegir(new Treball("TR01", m0, u1, "PLA Negre", LocalDateTime.now().minusHours(1), 2.5, 65.0));
        treballs.afegir(new Treball("TR02", m0, u2, "PETG Blanc", LocalDateTime.now().minusMinutes(30), 4.0, 120.0));
        treballs.afegir(new Treball("TR03", m0, u3, "ABS Gris", LocalDateTime.now(), 1.5, 45.0));

        if (maquines.getNumMaquines() > 2) {
            Maquina m2 = maquines.getMaquina(2);
            treballs.afegir(new Treball("TR04", m2, u2, "Resina Standard", LocalDateTime.now().minusMinutes(45), 3.0, 140.0));
        }

        if (maquines.getNumMaquines() > 4) {
            Maquina m4 = maquines.getMaquina(4);
            treballs.afegir(new Treball("TR05", m4, u3, "Fusta DM 3mm", LocalDateTime.now().minusMinutes(20), 1.0, 0.0));
            treballs.afegir(new Treball("TR06", m4, u1, "Metacrilat 5mm", LocalDateTime.now(), 1.5, 0.0));
        }

        if (maquines.getNumMaquines() > 6) {
            Maquina m6 = maquines.getMaquina(6);
            treballs.afegir(new Treball("TR07", m6, u1, "PLA Blau", LocalDateTime.now(), 5.0, 180.0));
        }
    }
}