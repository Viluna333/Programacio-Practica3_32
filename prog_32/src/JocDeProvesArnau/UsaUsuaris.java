package JocDeProvesArnau;

import java.io.FileNotFoundException;
import dades.*;

/**
 * Classe de proves unitàries per validar la jerarquia d'Usuari i LlistaUsuaris.
 */
public class UsaUsuaris {
    public static void main(String[] args) {
        System.out.println("=== 1. CREACIO D'USUARIS I POLIMORFISME ===");
        Estudiant est = new Estudiant("zoe", "Zoe Martinez", "zoe@estudiants.urv.cat", "Biotecnologia", 2025);
        Investigador inv = new Investigador("mserra", "Marta Serra", "marta@urv.cat", "DEIM", "PROJ-01");
        Empresa emp = new Empresa("acme", "Acme Corp", "info@acme.com", "B99887766", "Pere Pons");

        double costBase = 100.0;
        System.out.println("Estudiant (50% desc. de 100€) -> Esperat: 50.0 | Obtingut: " + est.calcularImportFinal(costBase)
                + " | Max treballs: " + est.getMaxTreballsPendents());
        System.out.println("Investigador (0% desc. de 100€) -> Esperat: 100.0 | Obtingut: " + inv.calcularImportFinal(costBase)
                + " | Max treballs: " + inv.getMaxTreballsPendents());
        System.out.println("Empresa (+30% rec. de 100€) -> Esperat: 130.0 | Obtingut: " + emp.calcularImportFinal(costBase)
                + " | Max treballs: " + emp.getMaxTreballsPendents());
        
        // Prova LimitTreballsSuperatException (Estudiant té màxim 2)
        try {
            est.validarLimitTreballs(2);
        } catch (LimitTreballsSuperatException e) {
            System.out.println("OK -> LimitTreballsSuperatException capturada: " + e.getMessage());
        }

        System.out.println("\n=== 2. PROVES DE LLISTAUSUARIS (ORDRE I CERCA BINARIA) ===");
        LlistaUsuaris llista = new LlistaUsuaris(10);
        try {
            llista.afegirUsuari(est); // zoe
            llista.afegirUsuari(inv); // mserra
            llista.afegirUsuari(emp); // acme

            System.out.println("Ordre alfabètic resultant (ha de ser acme, mserra, zoe):");
            for (Usuari u : llista.obtenirTotsUsuaris()) {
                System.out.println(" - " + u.getAlias() + " (" + u.getNom() + ")");
            }

            // Cerca binària
            Usuari trobat = llista.buscarUsuari("MSERRA");
            System.out.println("Cerca 'MSERRA': " + (trobat != null ? trobat.getNom() : "null"));
            System.out.println("Cerca 'noexisteix': " + llista.buscarUsuari("noexisteix"));

            // Filtratge per tipus
            System.out.println("Total empreses: " + llista.obtenirUsuarisPerTipus("EMPRESA").length);

            // Prova ElementRepetitException
            try {
                llista.afegirUsuari(new Estudiant("acme", "Duplicat", "dup@urv.cat", "ADE", 2024));
            } catch (ElementRepetitException e) {
                System.out.println("OK -> ElementRepetitException capturada: " + e.getMessage());
            }

            // Prova LlistaPlenaException
            LlistaUsuaris llistaPetita = new LlistaUsuaris(1);
            llistaPetita.afegirUsuari(est);
            try {
                llistaPetita.afegirUsuari(inv);
            } catch (LlistaPlenaException e) {
                System.out.println("OK -> LlistaPlenaException capturada: " + e.getMessage());
            }

        } catch (LlistaPlenaException | ElementRepetitException e) {
            System.err.println("Error inesperat: " + e.getMessage());
        }

        System.out.println("\n=== 3. PERSISTENCIA EN FITXERS ===");
        boolean guardat = llista.guardarFitxer("fitxers/usuaris_test.txt");
        System.out.println("Fitxer guardat correctament: " + guardat);

        LlistaUsuaris llistaCarregada = new LlistaUsuaris(20);
        try {
            llistaCarregada.carregarFitxer("fitxers/usuaris_test.txt");
            System.out.println("Usuaris carregats des del fitxer: " + llistaCarregada.getNumUsuaris());
        } catch (FileNotFoundException | LlistaPlenaException | ElementRepetitException e) {
            System.err.println("Error carregant fitxer: " + e.getMessage());
        }
    }
}
