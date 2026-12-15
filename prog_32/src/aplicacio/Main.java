package aplicacio;

import dades.ElementRepetitException;
import dades.Empresa;
import dades.Estudiant;
import dades.ImpressoraFilament;
import dades.ImpressoraResina;
import dades.Investigador;
import dades.LlistaMaquines;
import dades.LlistaPlenaException;
import dades.LlistaTreballs;
import dades.LlistaUsuaris;
import dades.Maquina;
import dades.TalladoraLaser;
import dades.Treball;
import dades.Usuari;
import grafica.FinestraTaller;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class Main {
    private static final String FITXER_USUARIS = "prog_32/fitxers/usuaris.txt";
    private static final String FITXER_MAQUINES = "prog_32/fitxers/maquines.txt";
    private static final String FITXER_TREBALLS = "prog_32/fitxers/treballs.txt";
    private static final DateTimeFormatter FORMAT_DATA_HORA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private static LocalDateTime dataHoraActual = LocalDateTime.now();
    private static final Scanner teclat = new Scanner(System.in);

    public static void main(String[] args) {
        LlistaUsuaris usuaris = new LlistaUsuaris(new Usuari[50], 0);
        LlistaMaquines maquines = new LlistaMaquines(new Maquina[50], 0);
        LlistaTreballs treballs = new LlistaTreballs(50);

        carregarDadesInicials(usuaris, maquines, treballs);
        iniciarInterficie(usuaris, maquines, treballs);
    }

    private static void carregarDadesInicials(LlistaUsuaris usuaris, LlistaMaquines maquines, LlistaTreballs treballs) {
        try {
            usuaris.carregarFitxer(FITXER_USUARIS);
            maquines.carregarFitxer(FITXER_MAQUINES);
            carregarTreballsText(FITXER_TREBALLS, maquines, usuaris, treballs);
        } catch (FileNotFoundException e) {
            System.out.println("Avís: No s'ha trobat fitxer inicial (" + e.getMessage() + "). Es continua amb dades buides.");
        } catch (Exception e) {
            System.out.println("Error carregant els fitxers inicials: " + e.getMessage());
        }
    }
    
    private static void carregarTreballsText(
            String nomFitxer,
            LlistaMaquines maquines,
            LlistaUsuaris usuaris,
            LlistaTreballs treballs) throws FileNotFoundException {
        java.io.File fitxer = new java.io.File(nomFitxer);
        if (!fitxer.exists()) {
            throw new FileNotFoundException(nomFitxer);
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        try (java.util.Scanner sc = new java.util.Scanner(fitxer)) {
            while (sc.hasNextLine()) {
                String linia = sc.nextLine().trim();
                if (linia.isEmpty() || linia.startsWith("#")) {
                    continue;
                }

                String[] camps = linia.split(";");
                if (camps.length < 8) {
                    continue;
                }

                String codi = camps[0].trim();
                String codiMaquina = camps[1].trim();
                String aliasUsuari = camps[2].trim();
                String material = camps[3].trim();
                LocalDateTime dataSolicitud = LocalDateTime.parse(camps[4].trim(), formatter);
                double duradaHores = Double.parseDouble(camps[5].trim());
                double quantitatMaterial = Double.parseDouble(camps[6].trim());
                String estat = camps[7].trim();

                Maquina m = maquines.buscarMaquina(codiMaquina);
                Usuari u = usuaris.buscarUsuari(aliasUsuari);

                if (m != null && u != null) {
                    Treball t = new Treball(codi, m, u, material, dataSolicitud, duradaHores, quantitatMaterial);
                    t.setEstat(estat);
                    try {
                        treballs.afegir(t);
                    } catch (Exception e) {
                        System.out.println("Avís afegint treball " + codi + ": " + e.getMessage());
                    }
                }
            }
        }
    }

    private static void iniciarInterficie(LlistaUsuaris usuaris, LlistaMaquines maquines, LlistaTreballs treballs) {
    System.out.println("\n1. Menú de consola");
    System.out.println("2. Interfície gràfica");
    System.out.print("Tria mode d'inici (per defecte consola): ");
    String mode = teclat.nextLine().trim();

    if (mode.equals("2")) {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                FinestraTaller finestra = new FinestraTaller(maquines, treballs);
                finestra.setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
                finestra.setVisible(true);
            }
        });
    } else {
        iniciarMenuConsola(usuaris, maquines, treballs);
        tancarAplicacio(usuaris, maquines, treballs);
    }
}

    private static void iniciarMenuConsola(LlistaUsuaris usuaris, LlistaMaquines maquines, LlistaTreballs treballs) {
        int opcio = 0;
        do {
            mostrarMenu();
            try {
                opcio = llegirEnter("Tria una opció (1-17): ");
                executarOpcio(opcio, usuaris, maquines, treballs);
            } catch (NumberFormatException e) {
                System.out.println("Error: Has d'introduir un número vàlid.");
            } catch (DateTimeParseException e) {
                System.out.println("Error: Format de data/hora incorrecte (usa dd/MM/yyyy HH:mm).");
            } catch (Exception e) {
                System.out.println("Error inesperat: " + e.getMessage());
            }
        } while (opcio != 17);
    }

    private static void tancarAplicacio(
            LlistaUsuaris usuaris,
            LlistaMaquines maquines,
            LlistaTreballs treballs) {
        System.out.print("Vols guardar els canvis als fitxers abans de sortir? (S/N): ");
        String resposta = teclat.nextLine().trim();

        if (resposta.equalsIgnoreCase("S")) {
            try {
                usuaris.guardarFitxer(FITXER_USUARIS);
                maquines.guardarFitxer(FITXER_MAQUINES);
                System.out.println("Canvis d'usuaris i màquines guardats correctament.");
            } catch (Exception e) {
                System.out.println("Error en guardar els fitxers: " + e.getMessage());
            }
        }

        teclat.close();
        System.out.println("Aplicació tancada.");
    }

    private static int llegirEnter(String missatge) {
        System.out.print(missatge);
        int valor = teclat.nextInt();
        teclat.nextLine();
        return valor;
    }

    private static double llegirDouble(String missatge) {
        while (true) {
            System.out.print(missatge);
            String entrada = teclat.nextLine();
            try {
                return Double.parseDouble(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Has d'introduir un número vàlid (fes servir punt si hi ha decimals).");
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println("\n=======================================================");
        System.out.println(" TALLER DE FABRICACIÓ DIGITAL URV [" + dataHoraActual.format(FORMAT_DATA_HORA) + "]");
        System.out.println("=======================================================");
        System.out.println(" 1. Indicar la data del dia d'avui i l'hora");
        System.out.println(" 2. Mostrar les dades de les llistes");
        System.out.println(" 3. Afegir una nova impressora 3D de filament");
        System.out.println(" 4. Afegir una nova impressora 3D de resina");
        System.out.println(" 5. Afegir una nova talladora làser");
        System.out.println(" 6. Mostrar el detall d'una màquina (per codi)");
        System.out.println(" 7. Mostrar el detall d'un usuari (per àlies)");
        System.out.println(" 8. Enviar un treball a una màquina");
        System.out.println(" 9. Cancel·lar un treball pendent");
        System.out.println("10. Iniciar el següent treball d'una màquina");
        System.out.println("11. Finalitzar el treball en curs d'una màquina");
        System.out.println("12. Mostrar els treballs pendents agrupats per tipus de màquina");
        System.out.println("13. Calcular la factura mensual d'un usuari");
        System.out.println("14. Mostrar la recaptació del taller entre dues dates");
        System.out.println("15. Mostrar les hores d'ús de cada màquina entre dues dates");
        System.out.println("16. Calcular l'usuari d'un tipus amb més hores de màquina");
        System.out.println("17. Sortir de l'aplicació");
        System.out.println("-------------------------------------------------------");
    }

    private static void executarOpcio(int opcio, LlistaUsuaris usuaris, LlistaMaquines maquines, LlistaTreballs treballs) {
        switch (opcio) {
            case 1:
                opcio1IndicarDataHora();
                break;
            case 2:
                opcio2MostrarLlistes(usuaris, maquines, treballs);
                break;
            case 3:
                opcio3AfegirImpressoraFilament(maquines);
                break;
            case 4:
                opcio4AfegirImpressoraResina(maquines);
                break;
            case 5:
                opcio5AfegirTalladoraLaser(maquines);
                break;
            case 6:
                opcio6DetallMaquina(maquines, treballs);
                break;
            case 7:
                opcio7DetallUsuari(usuaris, treballs);
                break;
            case 8:
                opcio8EnviarTreball(usuaris, maquines, treballs);
                break;
            case 9:
                opcio9CancelarTreball(treballs);
                break;
            case 10:
                opcio10IniciarSeguentTreball(maquines, treballs);
                break;
            case 11:
                opcio11FinalitzarTreballEnCurs(maquines, treballs);
                break;
            case 12:
                opcio12TreballsPendentsPerTipus(treballs);
                break;
            case 13:
                opcio13FacturaMensualUsuari(usuaris, treballs);
                break;
            case 14:
                opcio14RecaptacioEntreDates(treballs);
                break;
            case 15:
                opcio15HoresUsPerMaquinaEntreDates(maquines, treballs);
                break;
            case 16:
                opcio16UsuariMesHoresPerTipus(usuaris, treballs);
                break;
            case 17:
                System.out.println("Sortint de l'aplicació. Fins aviat!");
                break;
            default:
                System.out.println("Opció no vàlida. Tria un número entre 1 i 17.");
                break;
        }
    }

    private static void opcio1IndicarDataHora() {
        System.out.print("Introdueix la nova data i hora (dd/MM/yyyy HH:mm): ");
        String entrada = teclat.nextLine();
        dataHoraActual = LocalDateTime.parse(entrada, FORMAT_DATA_HORA);
        System.out.println("Data i hora actualitzades: " + dataHoraActual.format(FORMAT_DATA_HORA));
    }

    private static void opcio2MostrarLlistes(
            LlistaUsuaris usuaris,
            LlistaMaquines maquines,
            LlistaTreballs treballs) {
        System.out.println("\nQuina llista vols mostrar?");
        System.out.println("1. Usuaris");
        System.out.println("2. Màquines");
        System.out.println("3. Treballs");
        int llistaTriada = llegirEnter("Tria una llista (1-3): ");

        if (llistaTriada == 1) {
            System.out.println("Vols mostrar tots els usuaris o només els d'un tipus?");
            System.out.println("1. Tots");
            System.out.println("2. Filtrar per tipus");
            int filtre = llegirEnter("Tria una opció (1-2): ");

            if (filtre == 1) {
                imprimirUsuaris(usuaris, null);
            } else if (filtre == 2) {
                System.out.println("Tipus d'usuari disponibles:");
                System.out.println("1. Estudiant");
                System.out.println("2. Investigador");
                System.out.println("3. Empresa");
                int tipusUsuari = llegirEnter("Tria el tipus d'usuari (1-3): ");

                if (tipusUsuari == 1) {
                    imprimirUsuaris(usuaris, "estudiant");
                } else if (tipusUsuari == 2) {
                    imprimirUsuaris(usuaris, "investigador");
                } else if (tipusUsuari == 3) {
                    imprimirUsuaris(usuaris, "empresa");
                } else {
                    System.out.println("Tipus d'usuari no vàlid.");
                }
            } else {
                System.out.println("Opció de filtre no vàlida.");
            }
        } else if (llistaTriada == 2) {
            System.out.println("Vols mostrar totes les màquines o només les d'un tipus?");
            System.out.println("1. Totes");
            System.out.println("2. Filtrar per tipus");
            int filtre = llegirEnter("Tria una opció (1-2): ");

            if (filtre == 1) {
                imprimirMaquines(maquines, 0);
            } else if (filtre == 2) {
                System.out.println("Tipus de màquina disponibles:");
                System.out.println("1. Impressora 3D de filament");
                System.out.println("2. Impressora 3D de resina");
                System.out.println("3. Talladora làser");
                int tipusMaquina = llegirEnter("Tria el tipus de màquina (1-3): ");

                if (tipusMaquina >= 1 && tipusMaquina <= 3) {
                    imprimirMaquines(maquines, tipusMaquina);
                } else {
                    System.out.println("Tipus de màquina no vàlid.");
                }
            } else {
                System.out.println("Opció de filtre no vàlida.");
            }
        } else if (llistaTriada == 3) {
            imprimirTreballs(treballs);
        } else {
            System.out.println("Llista no vàlida.");
        }
    }

    private static void imprimirUsuaris(LlistaUsuaris usuaris, String filtreTipus) {
        int mostrats = 0;
        for (int i = 0; i < usuaris.getNumUsuaris(); i++) {
            Usuari u = usuaris.getUsuari(i);
            if (u != null && (filtreTipus == null || coincideixTipusUsuari(u, filtreTipus))) {
                mostrats++;
                System.out.println(mostrats + ". " + u.toString());
            }
        }
        if (mostrats == 0) {
            System.out.println("No hi ha usuaris per mostrar.");
        }
    }

    private static boolean coincideixTipusUsuari(Usuari u, String tipusBuscat) {
        return ("estudiant".equalsIgnoreCase(tipusBuscat) && u instanceof Estudiant)
                || ("investigador".equalsIgnoreCase(tipusBuscat) && u instanceof Investigador)
                || ("empresa".equalsIgnoreCase(tipusBuscat) && u instanceof Empresa);
    }

    private static void imprimirMaquines(LlistaMaquines maquines, int tipusFiltre) {
        int mostrades = 0;
        for (int i = 0; i < maquines.getNumMaquines(); i++) {
            Maquina m = maquines.getMaquina(i);
            boolean mateixTipus = m != null && (tipusFiltre == 0
                    || (tipusFiltre == 1 && m instanceof ImpressoraFilament)
                    || (tipusFiltre == 2 && m instanceof ImpressoraResina)
                    || (tipusFiltre == 3 && m instanceof TalladoraLaser));
            if (mateixTipus) {
                mostrades++;
                System.out.println(mostrades + ". " + m.toString());
            }
        }
        if (mostrades == 0) {
            System.out.println("No hi ha màquines per mostrar.");
        }
    }

    private static void imprimirTreballs(LlistaTreballs treballs) {
        if (treballs.getNElem() == 0) {
            System.out.println("No hi ha treballs registrats.");
            return;
        }
        for (int i = 0; i < treballs.getNElem(); i++) {
            Treball t = treballs.getTreball(i);
            if (t != null) {
                System.out.println((i + 1) + ". " + t.toString());
            }
        }
    }

    private static void opcio3AfegirImpressoraFilament(LlistaMaquines maquines) {
        System.out.println("\n--- Afegir nova impressora 3D de filament ---");
        System.out.print("Codi de màquina: ");
        String codi = teclat.nextLine();

        System.out.print("Model de la màquina: ");
        String model = teclat.nextLine();

        System.out.print("Laboratori on es troba la màquina: ");
        String laboratori = teclat.nextLine();

        double ampladaMax = llegirDouble("Amplada màxima: ");
        double profunditatMax = llegirDouble("Profunditat màxima: ");
        double alcadaMax = llegirDouble("Alçada màxima: ");
        double diametre = llegirDouble("Diàmetre de la peça: ");

        try {
            ImpressoraFilament novaImpressora = new ImpressoraFilament(
                    codi, model, laboratori, ampladaMax, profunditatMax, alcadaMax, diametre);
            maquines.afegirMaquina(novaImpressora);
            System.out.println("Impressora 3D de filament afegida correctament.");
        } catch (LlistaPlenaException | ElementRepetitException e) {
            System.out.println("No s'ha pogut afegir la màquina: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error en les dades de la màquina: " + e.getMessage());
        }
    }

    private static void opcio4AfegirImpressoraResina(LlistaMaquines maquines) {
        System.out.println("\n--- Afegir nova impressora 3D de resina ---");
        System.out.print("Codi de màquina: ");
        String codi = teclat.nextLine();

        System.out.print("Model de la màquina: ");
        String model = teclat.nextLine();

        System.out.print("Laboratori on es troba la màquina: ");
        String laboratori = teclat.nextLine();

        double capacitatTancMl = llegirDouble("Capacitat del tanc de resina (ml): ");
        double resolucioMicres = llegirDouble("Resolució de les micres: ");

        try {
            ImpressoraResina novaImpressora = new ImpressoraResina(
                    codi, model, laboratori, capacitatTancMl, resolucioMicres);
            maquines.afegirMaquina(novaImpressora);
            System.out.println("Impressora 3D de resina afegida correctament.");
        } catch (LlistaPlenaException | ElementRepetitException e) {
            System.out.println("No s'ha pogut afegir la màquina: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error en les dades de la màquina: " + e.getMessage());
        }
    }

    private static void opcio5AfegirTalladoraLaser(LlistaMaquines maquines) {
        System.out.println("\n--- Afegir nova talladora làser ---");
        System.out.print("Codi de màquina: ");
        String codi = teclat.nextLine();

        System.out.print("Model de la màquina: ");
        String model = teclat.nextLine();

        System.out.print("Laboratori on es troba la màquina: ");
        String laboratori = teclat.nextLine();

        double potenciaW = llegirDouble("Potència del làser (W): ");
        double ampladaTreball = llegirDouble("Amplada del treball: ");
        double profunditatTreball = llegirDouble("Profunditat del treball: ");

        try {
            TalladoraLaser novaTalladora = new TalladoraLaser(
                    codi, model, laboratori, potenciaW, ampladaTreball, profunditatTreball);
            maquines.afegirMaquina(novaTalladora);
            System.out.println("Talladora làser afegida correctament.");
        } catch (LlistaPlenaException | ElementRepetitException e) {
            System.out.println("No s'ha pogut afegir la màquina: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error en les dades de la màquina: " + e.getMessage());
        }
    }

    private static void opcio6DetallMaquina(LlistaMaquines maquines, LlistaTreballs treballs) {
        System.out.println("\n--- Detall d'una màquina ---");
        System.out.print("Introdueix el codi de la màquina: ");
        String codi = teclat.nextLine();

        Maquina m;
        try {
            m = maquines.buscarMaquina(codi);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }

        if (m == null) {
            System.out.println("No s'ha trobat cap màquina amb el codi '" + codi + "'.");
            return;
        }

        System.out.println("\nDades de la màquina:");
        System.out.println(m.toString());

        Treball enCurs = null;
        double esperaAcumulada = 0.0;

        for (int i = 0; i < treballs.getNElem(); i++) {
            Treball t = treballs.getTreball(i);
            if (t != null && t.getMaquina() != null
                    && t.getMaquina().getCodi().equalsIgnoreCase(codi)
                    && "en curs".equalsIgnoreCase(t.getEstat())) {
                enCurs = t;
            }
        }

        System.out.println("\nTreball en curs:");
        if (enCurs != null) {
            System.out.println(enCurs.toString());
            esperaAcumulada += enCurs.getDuradaHores();
        } else {
            System.out.println("Cap treball en curs.");
        }

        System.out.println("\nTreballs pendents (per ordre) i temps d'espera estimat:");
        int ordre = 1;
        for (int i = 0; i < treballs.getNElem(); i++) {
            Treball t = treballs.getTreball(i);
            if (t != null && t.getMaquina() != null && t.getMaquina().getCodi().equalsIgnoreCase(codi)
                    && "pendent".equalsIgnoreCase(t.getEstat())) {
                System.out.println(ordre + ". " + t.toString() + " | Espera estimada: " + esperaAcumulada + " h");
                esperaAcumulada += t.getDuradaHores();
                ordre++;
            }
        }

        if (ordre == 1) {
            System.out.println("No hi ha treballs pendents per a aquesta màquina.");
        }
    }

    private static void opcio7DetallUsuari(LlistaUsuaris usuaris, LlistaTreballs treballs) {
        System.out.println("\n--- Detall d'un usuari ---");
        System.out.print("Introdueix l'àlies de l'usuari: ");
        String alies = teclat.nextLine();

        Usuari u = usuaris.buscarUsuari(alies);
        if (u == null) {
            System.out.println("No s'ha trobat cap usuari amb l'àlies '" + alies + "'.");
            return;
        }

        System.out.println("\nDades de l'usuari:");
        System.out.println(u.toString());

        System.out.println("\nTreballs pendents de l'usuari:");
        int comptador = 0;
        for (int i = 0; i < treballs.getNElem(); i++) {
            Treball t = treballs.getTreball(i);
            if (t != null && t.getUsuari() != null && t.getUsuari().getAlias().equalsIgnoreCase(alies)
                    && "pendent".equalsIgnoreCase(t.getEstat())) {
                comptador++;
                System.out.println(comptador + ". " + t.toString());
            }
        }

        if (comptador == 0) {
            System.out.println("Aquest usuari no té cap treball pendent.");
        }
    }

    private static void opcio8EnviarTreball(LlistaUsuaris usuaris, LlistaMaquines maquines, LlistaTreballs treballs) {
        System.out.println("\n--- Enviar un treball a una màquina ---");

        System.out.print("Introdueix l'àlies de l'usuari: ");
        String alies = teclat.nextLine();

        Usuari u = usuaris.buscarUsuari(alies);
        if (u == null) {
            System.out.println("L'usuari no existeix. Indica el tipus (1=Estudiant, 2=Investigador, 3=Empresa):");
            int tipusNou = llegirEnter("Tipus (1-3): ");

            System.out.print("Nom: ");
            String nom = teclat.nextLine();
            System.out.print("Correu / contacte: ");
            String contacte = teclat.nextLine();

            if (tipusNou == 1) {
                System.out.print("Ensenyament: ");
                String ensenyament = teclat.nextLine();
                int anyInici = llegirEnter("Any d'inici: ");
                u = new Estudiant(alies, nom, contacte, ensenyament, anyInici);
            } else if (tipusNou == 2) {
                System.out.print("Departament: ");
                String departament = teclat.nextLine();
                System.out.print("Codi projecte: ");
                String codiProjecte = teclat.nextLine();
                u = new Investigador(alies, nom, contacte, departament, codiProjecte);
            } else if (tipusNou == 3) {
                System.out.print("CIF: ");
                String cif = teclat.nextLine();
                System.out.print("Persona de contacte: ");
                String personaContacte = teclat.nextLine();
                u = new Empresa(alies, nom, contacte, cif, personaContacte);
            } else {
                System.out.println("Tipus d'usuari no vàlid.");
                return;
            }

            try {
                usuaris.afegirUsuari(u);
            } catch (Exception e) {
                System.out.println("No s'ha pogut afegir l'usuari: " + e.getMessage());
                return;
            }
        }

        int pendentsUsuari = comptarPendentsOEnCursUsuari(treballs, alies);
        int maxPendents = u.getMaxTreballsPendents();
        if (pendentsUsuari >= maxPendents) {
            System.out.println("L'usuari ha arribat al màxim de treballs actius permesos (" + maxPendents + ").");
            return;
        }

        System.out.print("Introdueix el codi de la màquina: ");
        String codiMaquina = teclat.nextLine();

        Maquina m;
        try {
            m = maquines.buscarMaquina(codiMaquina);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }

        if (m == null) {
            System.out.println("No s'ha trobat cap màquina amb el codi '" + codiMaquina + "'.");
            return;
        }

        System.out.print("Codi del nou treball: ");
        String codiTreball = teclat.nextLine();

        System.out.print("Material: ");
        String material = teclat.nextLine();

        double duradaHores = llegirDouble("Durada estimada (hores): ");
        double quantitatMaterial = llegirDouble("Quantitat de material: ");

        if (!m.suportaMaterial(material)) {
            System.out.println("El material '" + material + "' no és compatible amb la màquina.");
            return;
        }

        if (!m.dinsLimits(duradaHores, quantitatMaterial)) {
            System.out.println("La durada o la quantitat de material superen els límits de la màquina.");
            return;
        }

        double esperaEstimat = 0.0;
        for (int i = 0; i < treballs.getNElem(); i++) {
            Treball t = treballs.getTreball(i);
            if (t != null && t.getMaquina() != null && codiMaquina.equalsIgnoreCase(t.getMaquina().getCodi())
                    && ("en curs".equalsIgnoreCase(t.getEstat()) || "pendent".equalsIgnoreCase(t.getEstat()))) {
                esperaEstimat += t.getDuradaHores();
            }
        }

        double importTotal = calcularImportUsuari(u, m, duradaHores, quantitatMaterial);

        Treball nouTreball = new Treball(codiTreball, m, u, material, dataHoraActual, duradaHores, quantitatMaterial);

        try {
            treballs.afegir(nouTreball);
        } catch (Exception e) {
            System.out.println("No s'ha pogut registrar el treball: " + e.getMessage());
            return;
        }

        System.out.println("\nTreball enviat correctament.");
        System.out.println("Temps d'espera estimat: " + esperaEstimat + " h");
        System.out.println("Import per a l'usuari: " + importTotal + " €");
    }

    private static void opcio9CancelarTreball(LlistaTreballs treballs) {
        System.out.println("\n--- Cancel·lar un treball pendent ---");
        System.out.print("Introdueix el codi del treball: ");
        String codi = teclat.nextLine();

        Treball t = treballs.cercarPerCodi(codi);
        if (t == null) {
            System.out.println("No s'ha trobat cap treball amb el codi '" + codi + "'.");
            return;
        }

        if (!"pendent".equalsIgnoreCase(t.getEstat())) {
            System.out.println("Només es poden cancel·lar treballs en estat 'pendent' (estat actual: " + t.getEstat() + ").");
            return;
        }

        boolean eliminat = treballs.eliminarPerCodi(codi);
        if (eliminat) {
            System.out.println("Treball cancel·lat i eliminat correctament.");
        } else {
            System.out.println("No s'ha pogut eliminar el treball.");
        }
    }

    private static void opcio10IniciarSeguentTreball(
            LlistaMaquines maquines,
            LlistaTreballs treballs) {
        System.out.println("\n--- Iniciar el següent treball d'una màquina ---");
        System.out.print("Introdueix el codi de la màquina: ");
        String codi = teclat.nextLine();

        Maquina m;
        try {
            m = maquines.buscarMaquina(codi);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }

        if (m == null) {
            System.out.println("No s'ha trobat cap màquina amb el codi '" + codi + "'.");
            return;
        }

        for (int i = 0; i < treballs.getNElem(); i++) {
            Treball t = treballs.getTreball(i);
            if (t != null && t.getMaquina() != null && codi.equalsIgnoreCase(t.getMaquina().getCodi())
                    && "en curs".equalsIgnoreCase(t.getEstat())) {
                System.out.println("La màquina ja té un treball en curs (" + t.getCodi() + "). Cal finalitzar-lo abans d'iniciar-ne un altre.");
                return;
            }
        }

        for (int i = 0; i < treballs.getNElem(); i++) {
            Treball t = treballs.getTreball(i);
            if (t != null && t.getMaquina() != null && codi.equalsIgnoreCase(t.getMaquina().getCodi())
                    && "pendent".equalsIgnoreCase(t.getEstat())) {
                t.setEstat("en curs");
                System.out.println("Treball iniciat correctament (ara 'en curs'): " + t.getCodi());
                return;
            }
        }

        System.out.println("No hi ha cap treball pendent per a la màquina '" + codi + "'.");
    }

    private static void opcio11FinalitzarTreballEnCurs(
            LlistaMaquines maquines,
            LlistaTreballs treballs) {
        System.out.println("\n--- Finalitzar el treball en curs d'una màquina ---");
        System.out.print("Introdueix el codi de la màquina: ");
        String codi = teclat.nextLine();

        Maquina m;
        try {
            m = maquines.buscarMaquina(codi);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }

        if (m == null) {
            System.out.println("No s'ha trobat cap màquina amb el codi '" + codi + "'.");
            return;
        }

        for (int i = 0; i < treballs.getNElem(); i++) {
            Treball t = treballs.getTreball(i);
            if (t != null && t.getMaquina() != null && codi.equalsIgnoreCase(t.getMaquina().getCodi())
                    && "en curs".equalsIgnoreCase(t.getEstat())) {
                t.setEstat("acabat");
                System.out.println("Treball finalitzat correctament (ara 'acabat'): " + t.getCodi());
                return;
            }
        }

        System.out.println("No hi ha cap treball en curs per a la màquina '" + codi + "'.");
    }

    private static void opcio12TreballsPendentsPerTipus(LlistaTreballs treballs) {
        System.out.println("\n--- Treballs pendents del taller agrupats per tipus de màquina ---");

        String[] tipusMaquines = {"filament", "resina", "laser"};
        String[] etiquetes = {"Impressores de filament", "Impressores de resina", "Talladores làser"};

        for (int tIdx = 0; tIdx < tipusMaquines.length; tIdx++) {
            System.out.println("\n[" + etiquetes[tIdx] + "]");
            int comptador = 0;

            for (int i = 0; i < treballs.getNElem(); i++) {
                Treball t = treballs.getTreball(i);
                if (t != null && t.getMaquina() != null && "pendent".equalsIgnoreCase(t.getEstat())) {
                    Maquina m = t.getMaquina();
                    boolean coincideTipus = (tIdx == 0 && m instanceof ImpressoraFilament)
                            || (tIdx == 1 && m instanceof ImpressoraResina)
                            || (tIdx == 2 && m instanceof TalladoraLaser);
                    if (coincideTipus) {
                        long diesSollicitud = 0;
                        if (t.getDataSolicitud() != null) {
                            diesSollicitud = ChronoUnit.DAYS.between(
                                    t.getDataSolicitud().toLocalDate(), dataHoraActual.toLocalDate());
                            if (diesSollicitud < 0) {
                                diesSollicitud = 0;
                            }
                        }

                        comptador++;
                        System.out.println(comptador + ". " + t.toString() + " | Sol·licitat fa " + diesSollicitud + " dies");
                    }
                }
            }

            if (comptador == 0) {
                System.out.println("Cap treball pendent en aquest grup.");
            }
        }
    }

    private static void opcio13FacturaMensualUsuari(
            LlistaUsuaris usuaris,
            LlistaTreballs treballs) {
        System.out.println("\n--- Factura mensual d'un usuari ---");
        System.out.print("Introdueix l'àlies de l'usuari: ");
        String alies = teclat.nextLine();

        Usuari u = usuaris.buscarUsuari(alies);
        if (u == null) {
            System.out.println("No s'ha trobat cap usuari amb l'àlies '" + alies + "'.");
            return;
        }

        int any = llegirEnter("Introdueix l'any (ex. 2026): ");
        int mes = llegirEnter("Introdueix el mes (1-12): ");

        if (mes < 1 || mes > 12) {
            System.out.println("El mes ha d'estar entre 1 i 12.");
            return;
        }

        System.out.println("\nFactura de l'usuari '" + alies + "' (" + mes + "/" + any + "):");
        double totalFactura = 0.0;
        int comptador = 0;

        for (int i = 0; i < treballs.getNElem(); i++) {
            Treball t = treballs.getTreball(i);
            if (t != null && t.getUsuari() != null && alies.equalsIgnoreCase(t.getUsuari().getAlias())
                    && "acabat".equalsIgnoreCase(t.getEstat()) && t.getDataFinal() != null
                    && t.getDataFinal().getYear() == any && t.getDataFinal().getMonthValue() == mes) {

                double importTreball = calcularImportUsuari(
                        t.getUsuari(), t.getMaquina(), t.getDuradaHores(), t.getQuantitatMaterial());

                comptador++;
                totalFactura += importTreball;
                System.out.println(comptador + ". " + t.toString() + " | Import: " + importTreball + " €");
            }
        }

        if (comptador == 0) {
            System.out.println("No hi ha treballs acabats en aquest període per a l'usuari.");
        } else {
            System.out.println("----------------------------------------");
            System.out.println("Total factura: " + totalFactura + " €");
        }
    }

    private static void opcio14RecaptacioEntreDates(LlistaTreballs treballs) {
        System.out.println("\n--- Recaptació del taller entre dues dates ---");
        System.out.print("Introdueix la data d'inici (AAAA-MM-DD): ");
        String textInici = teclat.nextLine().trim();

        System.out.print("Introdueix la data de fi (AAAA-MM-DD): ");
        String textFi = teclat.nextLine().trim();

        LocalDate dataInici;
        LocalDate dataFi;
        try {
            dataInici = LocalDate.parse(textInici);
            dataFi = LocalDate.parse(textFi);
        } catch (DateTimeParseException e) {
            System.out.println("Format de data no vàlid. Usa AAAA-MM-DD (ex. 2026-05-01).");
            return;
        }

        if (dataFi.isBefore(dataInici)) {
            System.out.println("La data de fi no pot ser anterior a la data d'inici.");
            return;
        }

        String[] tipusMaquines = {"filament", "resina", "laser"};
        String[] etiquetesMaquines = {"Impressores de filament", "Impressores de resina", "Talladores làser"};
        double[] totalsMaquina = new double[tipusMaquines.length];

        String[] tipusUsuaris = {"estudiant", "investigador", "empresa"};
        String[] etiquetesUsuaris = {"Estudiants", "Investigadors", "Empreses"};
        double[] totalsUsuari = new double[tipusUsuaris.length];

        double totalGeneral = 0.0;

        for (int i = 0; i < treballs.getNElem(); i++) {
            Treball t = treballs.getTreball(i);
            if (t != null && "acabat".equalsIgnoreCase(t.getEstat()) && t.getDataFinal() != null) {
                LocalDate diaFinal = t.getDataFinal().toLocalDate();
                if (!diaFinal.isBefore(dataInici) && !diaFinal.isAfter(dataFi)) {
                    double importTreball = calcularImportUsuari(
                            t.getUsuari(), t.getMaquina(), t.getDuradaHores(), t.getQuantitatMaterial());

                    totalGeneral += importTreball;

                    if (t.getMaquina() != null) {
                        Maquina m = t.getMaquina();
                        int mIdx = -1;
                        if (m instanceof ImpressoraFilament) {
                            mIdx = 0;
                        } else if (m instanceof ImpressoraResina) {
                            mIdx = 1;
                        } else if (m instanceof TalladoraLaser) {
                            mIdx = 2;
                        }
                        if (mIdx >= 0) {
                            totalsMaquina[mIdx] += importTreball;
                        }
                    }

                    if (t.getUsuari() != null) {
                        Usuari u = t.getUsuari();
                        int uIdx = -1;
                        if (u instanceof Estudiant) {
                            uIdx = 0;
                        } else if (u instanceof Investigador) {
                            uIdx = 1;
                        } else if (u instanceof Empresa) {
                            uIdx = 2;
                        }
                        if (uIdx >= 0) {
                            totalsUsuari[uIdx] += importTreball;
                        }
                    }
                }
            }
        }

        System.out.println("\nRecaptació total del " + dataInici + " al " + dataFi + ": " + totalGeneral + " €");

        System.out.println("\nDesglossament per tipus de màquina:");
        for (int mIdx = 0; mIdx < etiquetesMaquines.length; mIdx++) {
            System.out.println("- " + etiquetesMaquines[mIdx] + ": " + totalsMaquina[mIdx] + " €");
        }

        System.out.println("\nDesglossament per tipus d'usuari:");
        for (int uIdx = 0; uIdx < etiquetesUsuaris.length; uIdx++) {
            System.out.println("- " + etiquetesUsuaris[uIdx] + ": " + totalsUsuari[uIdx] + " €");
        }
    }

    private static void opcio15HoresUsPerMaquinaEntreDates(LlistaMaquines maquines, LlistaTreballs treballs) {
        System.out.println("\n--- Hores d'ús per màquina entre dues dates ---");
        System.out.print("Introdueix la data d'inici (AAAA-MM-DD): ");
        String textInici = teclat.nextLine().trim();

        System.out.print("Introdueix la data de fi (AAAA-MM-DD): ");
        String textFi = teclat.nextLine().trim();

        LocalDate dataInici;
        LocalDate dataFi;
        try {
            dataInici = LocalDate.parse(textInici);
            dataFi = LocalDate.parse(textFi);
        } catch (DateTimeParseException e) {
            System.out.println("Format de data no vàlid. Usa AAAA-MM-DD (ex. 2026-05-01).");
            return;
        }

        if (dataFi.isBefore(dataInici)) {
            System.out.println("La data de fi no pot ser anterior a la data d'inici.");
            return;
        }

        System.out.println("\nHores d'ús del " + dataInici + " al " + dataFi + ":");

        for (int mIdx = 0; mIdx < maquines.getNumMaquines(); mIdx++) {
            Maquina m = maquines.getMaquina(mIdx);
            if (m != null) {
                double horesUs = 0.0;

                for (int i = 0; i < treballs.getNElem(); i++) {
                    Treball t = treballs.getTreball(i);
                    if (t != null && t.getMaquina() != null && m.getCodi() != null
                            && m.getCodi().equalsIgnoreCase(t.getMaquina().getCodi())) {
                        LocalDate dataReferencia = null;
                        if (t.getDataFinal() != null) {
                            dataReferencia = t.getDataFinal().toLocalDate();
                        } else if (t.getDataSolicitud() != null) {
                            dataReferencia = t.getDataSolicitud().toLocalDate();
                        }

                        if (dataReferencia != null && !dataReferencia.isBefore(dataInici) && !dataReferencia.isAfter(dataFi)
                                && !"pendent".equalsIgnoreCase(t.getEstat())) {
                            horesUs += t.getDuradaHores();
                        }
                    }
                }

                System.out.println("- Màquina '" + m.getCodi() + "': " + horesUs + " h");
            }
        }
    }

    private static void opcio16UsuariMesHoresPerTipus(LlistaUsuaris usuaris, LlistaTreballs treballs) {
        System.out.println("\n--- Usuari d'un cert tipus amb més hores de màquina ---");
        System.out.print("Introdueix el tipus d'usuari (estudiant, investigador, empresa): ");
        String tipusBuscat = teclat.nextLine().trim();

        if (!"estudiant".equalsIgnoreCase(tipusBuscat) && !"investigador".equalsIgnoreCase(tipusBuscat)
                && !"empresa".equalsIgnoreCase(tipusBuscat)) {
            System.out.println("Tipus d'usuari no vàlid.");
            return;
        }

        Usuari millorUsuari = null;
        double maxHores = -1.0;
        for (int uIdx = 0; uIdx < usuaris.getNumUsuaris(); uIdx++) {
            Usuari u = usuaris.getUsuari(uIdx);
            boolean mateixTipus = u != null && coincideixTipusUsuari(u, tipusBuscat);

            if (mateixTipus) {
                double horesUsuari = 0.0;
                for (int tIdx = 0; tIdx < treballs.getNElem(); tIdx++) {
                    Treball t = treballs.getTreball(tIdx);
                    if (t != null && t.getUsuari() != null && u.getAlias() != null
                            && u.getAlias().equalsIgnoreCase(t.getUsuari().getAlias())
                            && !"pendent".equalsIgnoreCase(t.getEstat())) {
                        horesUsuari += t.getDuradaHores();
                    }
                }
                if (millorUsuari == null || horesUsuari > maxHores) {
                    millorUsuari = u;
                    maxHores = horesUsuari;
                }
            }
        }

        if (millorUsuari == null) {
            System.out.println("No hi ha cap usuari del tipus '" + tipusBuscat + "'.");
        } else {
            System.out.println("L'usuari de tipus '" + tipusBuscat + "' amb més hores d'ús és:");
            System.out.println(millorUsuari.toString() + " | Total hores: " + maxHores + " h");
        }
    }

    private static int comptarPendentsOEnCursUsuari(LlistaTreballs treballs, String alies) {
        int comptador = 0;
        for (int i = 0; i < treballs.getNElem(); i++) {
            Treball t = treballs.getTreball(i);
            if (t != null && t.getUsuari() != null && alies.equalsIgnoreCase(t.getUsuari().getAlias())
                    && ("pendent".equalsIgnoreCase(t.getEstat()) || "en curs".equalsIgnoreCase(t.getEstat()))) {
                comptador++;
            }
        }
        return comptador;
    }

    private static double calcularImportUsuari(Usuari u, Maquina m, double hores, double quantitat) {
        if (m == null) {
            return 0.0;
        }
        double costBase = m.CalculaCost(hores, quantitat);
        return (u != null) ? u.calcularImportFinal(costBase) : costBase;
    }
}