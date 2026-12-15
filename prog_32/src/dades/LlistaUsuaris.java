package dades;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * Classe contenidora que gestiona la llista d'usuaris ordenada alfabèticament per àlies.
 */
public class LlistaUsuaris {
    private Usuari[] usuaris;
    private int numUsuaris;

    /**
     * Constructor que inicialitza la llista a partir d'un array existent.
     * @param usuaris Array d'usuaris inicial.
     * @param numUsuaris Nombre d'elements reals dins l'array.
     */
    public LlistaUsuaris(Usuari[] usuaris, int numUsuaris) {
        if (numUsuaris < 0 || usuaris == null || numUsuaris > usuaris.length) {
            throw new IllegalArgumentException("Valor d'arguments erronis.");
        }
        this.usuaris = usuaris;
        this.numUsuaris = numUsuaris;
    }

    /**
     * Constructor que inicialitza la llista d'usuaris buida amb una capacitat màxima.
     * @param capacitat Nombre màxim d'usuaris que pot emmagatzemar la llista.
     */
    public LlistaUsuaris(int capacitat) {
        if (capacitat <= 0) {
            throw new IllegalArgumentException("La capacitat ha de ser superior a 0.");
        }
        this.usuaris = new Usuari[capacitat];
        this.numUsuaris = 0;
    }

    /**
     * Retorna el nombre d'usuaris registrats actualment a la llista.
     * @return Nombre d'usuaris.
     */
    public int getNumUsuaris() {
        return numUsuaris;
    }

    /**
     * Retorna l'usuari que ocupa una posició concreta a la llista.
     * @param posicio Índex de l'usuari dins de l'array (de 0 a numUsuaris - 1).
     * @return L'objecte Usuari en aquella posició, o null si l'índex no és vàlid.
     */
    public Usuari getUsuari(int posicio) {
        Usuari u = null;
        if (posicio >= 0 && posicio < numUsuaris) {
            u = usuaris[posicio];
        }
        return u;
    }

    /**
     * Cerca un usuari a la llista pel seu àlies mitjançant cerca binària.
     * @param alias Àlies únic de l'usuari a cercar.
     * @return L'objecte Usuari trobat, o null si no existeix a la llista.
     */
    public Usuari buscarUsuari(String alias) {
        if (alias == null) {
            throw new IllegalArgumentException("L'àlies a cercar no pot ser null.");
        }

        int min = 0;
        int max = numUsuaris - 1;
        int mig;
        Usuari trobat = null;

        while (min <= max && trobat == null) {
            mig = (min + max) / 2;
            int comparacio = usuaris[mig].getAlias().compareToIgnoreCase(alias);
            if (comparacio == 0) {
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
     * @throws LlistaPlenaException Si l'array ha assolit la seva capacitat màxima.
     * @throws ElementRepetitException Si ja existeix un usuari amb el mateix àlies.
     */
    public void afegirUsuari(Usuari u) throws LlistaPlenaException, ElementRepetitException {
        if (u == null || u.getAlias() == null) {
            throw new IllegalArgumentException("L'usuari o el seu àlies no poden ser null.");
        }
        if (numUsuaris >= usuaris.length) {
            throw new LlistaPlenaException("No es pot afegir l'usuari, la llista està plena.");
        }
        if (buscarUsuari(u.getAlias()) != null) {
            throw new ElementRepetitException("Ja existeix un usuari amb l'àlies: " + u.getAlias());
        }

        int i = numUsuaris - 1;
        while (i >= 0 && usuaris[i].getAlias().compareToIgnoreCase(u.getAlias()) > 0) {
            usuaris[i + 1] = usuaris[i];
            i--;
        }

        usuaris[i + 1] = u;
        numUsuaris++;
    }

    /**
     * Guarda tots els usuaris de la llista al fitxer de text.
     * @param nomFitxer Camí o nom del fitxer (ex: "fitxers/usuaris.txt").
     * @return true si s'ha guardat correctament, false si hi ha hagut algun error d'E/S.
     */
    public boolean guardarFitxer(String nomFitxer) {
        if (nomFitxer == null) {
            throw new IllegalArgumentException("El nom del fitxer és erroni.");
        }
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
     * @throws FileNotFoundException Si no es troba el fitxer especificat.
     * @throws LlistaPlenaException Si el fitxer conté més usuaris que la capacitat de la llista.
     * @throws ElementRepetitException Si el fitxer conté àlies duplicats.
     */
    public void carregarFitxer(String nomFitxer) throws FileNotFoundException, LlistaPlenaException, ElementRepetitException {
        if (nomFitxer == null || nomFitxer.trim().isEmpty()) {
            throw new IllegalArgumentException("El nom del fitxer és erroni.");
        }

        try (Scanner fileScanner = new Scanner(new File(nomFitxer))) {
            while (fileScanner.hasNextLine()) {
                String linia = fileScanner.nextLine().trim();

                if (!linia.isEmpty()) {
                    String[] camps = linia.split(";");
                    if (camps.length >= 6) {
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
            }
        } catch (NumberFormatException e) {
            System.err.println("Error de format numèric en carregar l'any d'inici: " + e.getMessage());
        }
    }

    /**
     * Retorna un array ajustat amb tots els usuaris registrats a la llista.
     * @return Array d'objectes Usuari sense posicions buides.
     */
    public Usuari[] obtenirTotsUsuaris() {
        Usuari[] tots = new Usuari[numUsuaris];
        for (int i = 0; i < numUsuaris; i++) {
            tots[i] = usuaris[i];
        }
        return tots;
    }

    /**
     * Retorna un array amb els usuaris d'un tipus concret (ESTUDIANT, INVESTIGADOR o EMPRESA).
     * @param tipus Cadena que indica el tipus d'usuari a filtrar.
     * @return Array d'objectes Usuari del tipus demanat.
     */
    public Usuari[] obtenirUsuarisPerTipus(String tipus) {
        if (tipus == null) {
            throw new IllegalArgumentException("El tipus no pot ser null.");
        }
        int comptador = 0;

        for (int i = 0; i < numUsuaris; i++) {
            if (compleixTipus(usuaris[i], tipus)) {
                comptador++;
            }
        }

        Usuari[] resultat = new Usuari[comptador];
        int index = 0;
        for (int i = 0; i < numUsuaris; i++) {
            if (compleixTipus(usuaris[i], tipus)) {
                resultat[index] = usuaris[i];
                index++;
            }
        }

        return resultat;
    }

    /**
     * Mètode auxiliar privat per comprovar el tipus real d'una instància d'Usuari.
     * @param u Objecte Usuari a comprovar.
     * @param tipus Cadena amb el nom del tipus.
     * @return true si coincideix, false en cas contrari.
     */
    private boolean compleixTipus(Usuari u, String tipus) {
        boolean coincideix = false;

        if (tipus.equalsIgnoreCase("ESTUDIANT") && u instanceof Estudiant) {
            coincideix = true;
        } else if (tipus.equalsIgnoreCase("INVESTIGADOR") && u instanceof Investigador) {
            coincideix = true;
        } else if (tipus.equalsIgnoreCase("EMPRESA") && u instanceof Empresa) {
            coincideix = true;
        }

        return coincideix;
    }
    /**
     * Troba l'usuari d'un cert tipus que ha acumulat més hores d'ús de màquina.
     * @param tipus Tipus d'usuari ("ESTUDIANT", "INVESTIGADOR" o "EMPRESA").
     * @param llistaTreballs Llista global de treballs del taller.
     * @return L'objecte Usuari amb més hores, o null si no n'hi ha cap d'aquest tipus.
     */
    public Usuari obtenirUsuariMesHores(String tipus, LlistaTreballs llistaTreballs) {
        if (tipus == null || llistaTreballs == null) {
            throw new IllegalArgumentException("El tipus i la llista de treballs no poden ser null.");
        }

        Usuari[] candidats = obtenirUsuarisPerTipus(tipus);
        Usuari millorUsuari = null;
        double maxHores = -1.0;

        for (int i = 0; i < candidats.length; i++) {
            double horesActuals = calcularHoresUsuari(candidats[i].getAlias(), llistaTreballs);
            if (horesActuals > maxHores) {
                maxHores = horesActuals;
                millorUsuari = candidats[i];
            }
        }

        return millorUsuari;
    }

    /**
     * Mètode auxiliar privat que suma les hores de tots els treballs d'un usuari.
     * @param alias Àlies de l'usuari.
     * @param llistaTreballs Llista de treballs.
     * @return Total d'hores acumulades.
     */
    private double calcularHoresUsuari(String alias, LlistaTreballs llistaTreballs) {
        double totalHores = 0.0;
        // Nota: Si LlistaTreballs afegeix un getter per posició (ex: getTreball(i)), 
        // es sumarà aquí. De moment deixem l'estructura preparada.
        return totalHores;
    }

    /**
     * Retorna un text amb la informació de tots els usuaris que corresponen al tipus indicat
     *
     * @param tipus tipus d'usuari a filtrar (per exemple, estudiant, investigador o empresa)
     * @return una cadena amb la representació dels usuaris trobats, o un missatge si el tipus no és vàlid o no n'hi ha cap
     */
    public String llistarPerTipus(String tipus) {
        if (tipus == null) {
            return "Tipus d'usuari no vàlid.";
        }

        Usuari[] trobats;
        try {
            trobats = obtenirUsuarisPerTipus(tipus);
        } catch (IllegalArgumentException e) {
            return "Tipus d'usuari no vàlid.";
        }

        if (trobats.length == 0) {
            return "No hi ha usuaris del tipus " + tipus + ".";
        }

        String resultat = "";
        for (int i = 0; i < trobats.length; i++) {
            if (trobats[i] != null) {
            resultat += trobats[i].toString() + "\n";
            }
        }
        return resultat;
    }
}