package dades;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class LlistaUsuaris{
    private Usuari[] usuaris;
    private int numUsuaris;

    public LlistaUsuaris(Usuari[] usuaris, int numUsuaris) {
        this.usuaris = usuaris;
        this.numUsuaris = numUsuaris;
    }

        public Usuari buscarUsuari(String alias){
            int min = 0;
            int max = numUsuaris - 1;
            int mig;
            Usuari trobat = null;

            while (min <= max && trobat == null){
                mig = (min + max) / 2;
                int comparacio = usuaris[mig].getAlias().compareToIgnoreCase(alias);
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

    /**
     * Afegeix un nou usuari a la llista mantenint l'ordre alfabètic pel seu àlies.
     * @param u Usuari a afegir.
     * @return true si s'ha pogut afegir, false si ja existeix o la llista està plena.
     */
    public boolean afegirUsuari(Usuari u) {
        boolean afegit = false;

        if (numUsuaris < usuaris.length && buscarUsuari(u.getAlias()) == null) {
            int i = numUsuaris - 1;

            while (i >= 0 && usuaris[i].getAlias().compareToIgnoreCase(u.getAlias()) > 0) {
                usuaris[i + 1] = usuaris[i];
                i--;
            }

            usuaris[i + 1] = u;
            numUsuaris++;
            afegit = true;
        }

        return afegit;
    }

    /**
     * Guarda tots els usuaris de la llista al fitxer de text.
     * @param nomFitxer Camí o nom del fitxer (ex: "fitxers/usuaris.txt").
     * @return true si s'ha guardat correctament, false si hi ha hagut algun error d'E/S.
     */
    public boolean guardarFitxer(String nomFitxer) {
        boolean exit = false;

        try (PrintWriter pw = new PrintWriter(new FileWriter(nomFitxer))) {
            for (int i = 0; i < numUsuaris; i++) {
                pw.println(usuaris[i].aFormatFitxer());
            }
            exit = true;
        } catch (IOException e) {
            System.err.println("Error en guardar el fitxer d'usuaris: " + e.getMessage());
        }

        return exit;
    }

    /**
     * Llegeix les dades del fitxer de text i inicialitza la llista d'usuaris a memòria.
     * @param nomFitxer Camí o nom del fitxer (ex: "fitxers/usuaris.txt").
     * @return true si s'ha pogut carregar correctament, false si no s'ha trobat el fitxer o hi ha hagut un error.
     */
    public boolean carregarFitxer(String nomFitxer) {
        boolean exit = false;

        try (Scanner fileScanner = new Scanner(new File(nomFitxer))) {
            while (fileScanner.hasNextLine()) {
                String linia = fileScanner.nextLine().trim();

                if (!linia.isEmpty()) {
                    String[] camps = linia.split(";");
                    String tipus = camps[0];
                    String alias = camps[1];
                    String nom = camps[2];
                    String correu = camps[3];

                    Usuari nouUsuari = null;

                    if (tipus.equalsIgnoreCase("ESTUDIANT")) {
                        String ensenyament = camps[4];
                        int anyInici = Integer.parseInt(camps[5]);
                        nouUsuari = new Estudiant(alias, nom, correu, ensenyament, anyInici);
                    } else if (tipus.equalsIgnoreCase("INVESTIGADOR")) {
                        String departament = camps[4];
                        String codiProjecte = camps[5];
                        nouUsuari = new Investigador(alias, nom, correu, departament, codiProjecte);
                    } else if (tipus.equalsIgnoreCase("EMPRESA")) {
                        String cif = camps[4];
                        String personaContacte = camps[5];
                        nouUsuari = new Empresa(alias, nom, correu, cif, personaContacte);
                    }

                    if (nouUsuari != null) {
                        afegirUsuari(nouUsuari);
                    }
                }
            }
            exit = true;
        } catch (FileNotFoundException e) {
            System.err.println("Fitxer d'usuaris no trobat: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Error de format numèric en carregar l'any d'inici de l'estudiant: " + e.getMessage());
        }

        return exit;
    }

    
}