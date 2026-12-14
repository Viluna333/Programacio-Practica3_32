package aplicacio;

import consola.AppConsola;
import dades.LlistaMaquines;
import dades.LlistaTreballs;
import dades.LlistaUsuaris;
import excepcions.TallerException;
import grafica.AppGrafica;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    private static final String FITXER_USUARIS = "fitxers/usuaris.txt";
    private static final String FITXER_MAQUINES = "fitxers/maquines.txt";
    private static final String FITXER_TREBALLS = "fitxers/treballs.txt";
    private static final DateTimeFormatter FORMAT_DATA_HORA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private static LocalDateTime dataHoraActual = LocalDateTime.now();
    private static final Scanner teclat = new Scanner(System.in);

    public static void main(String[] args) {
        
        LlistaUsuaris usuaris = new LlistaUsuaris();
        LlistaMaquines maquines = new LlistaMaquines();
        LlistaTreballs treballs = new LlistaTreballs();

        carregarDadesInicials(usuaris, maquines, treballs);
        iniciarInterficie(usuaris, maquines, treballs);
        tancarAplicacio(usuaris, maquines, treballs);
    }

    private static void carregarDadesInicials(
            LlistaUsuaris usuaris,
            LlistaMaquines maquines,
            LlistaTreballs treballs) {
        try {
            llegir_BufferedReader_Usuaris();
            llegir_BufferedReader_Maquines();
            llegir_BufferedReader_Treballs();
        } catch (FileNotFoundException e) {
            System.out.println("Avís: No s'ha trobat fitxer inicial (" + e.getMessage() + "). Es continua amb dades buides.");
        } catch (IOException e) {
            System.out.println("Error llegint els fitxers inicials: " + e.getMessage());
        }
    }

    private static void llegir_BufferedReader_Usuaris() throws IOException {
        BufferedReader f = new BufferedReader(new FileReader("fitxers/usuaris.txt"));
        String frase = "";
        frase = f.readLine();
        while (frase != null) {
            tractar_frase_split(frase);
            frase = f.readLine();
        }
        f.close();
    }

    private static void llegir_BufferedReader_Maquines() throws IOException {
        BufferedReader f = new BufferedReader(new FileReader("fitxers/maquines.txt"));
        String frase = "";
        frase = f.readLine();
        while (frase != null) {
            tractar_frase_split(frase);
            frase = f.readLine();
        }
        f.close();
    }

    private static void llegir_BufferedReader_Treballs() throws IOException {
        BufferedReader f = new BufferedReader(new FileReader("fitxers/treballs.txt"));
        String frase = "";
        frase = f.readLine();
        while (frase != null) {
            tractar_frase_split(frase);
            frase = f.readLine();
        }
        f.close();
    }

    private static void tractar_frase_split(String frase) {
        String[] trossos = frase.split(";");
        if (trossos.length > 0) {
            
        }
    }

    private static void iniciarInterficie(
            LlistaUsuaris usuaris,
            LlistaMaquines maquines,
            LlistaTreballs treballs) {
        System.out.println("\n1. Menú de consola");
        System.out.println("2. Interfície gràfica");
        System.out.print("Tria mode d'inici (per defecte consola): ");
        String mode = teclat.nextLine().trim();

        if (mode.equals("2")) {
            new AppGrafica();
        } else if (mode.equals("1")) {
            new AppConsola();
            iniciarMenuConsola(usuaris, maquines, treballs);
        } else {
            iniciarMenuConsola(usuaris, maquines, treballs);
        }
    }

    private static void iniciarMenuConsola(
            LlistaUsuaris usuaris,
            LlistaMaquines maquines,
            LlistaTreballs treballs) {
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
            } catch (TallerException e) {
                System.out.println("Error de gestió del taller: " + e.getMessage());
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
                escriure_BufferedWriter_Usuaris(usuaris.toString());
                escriure_BufferedWriter_Maquines(maquines.toString());
                escriure_BufferedWriter_Treballs(treballs.toString());
                System.out.println("Canvis guardats correctament als fitxers.");
            } catch (IOException e) {
                System.out.println("Error en guardar els fitxers: " + e.getMessage());
            }
        }

        teclat.close();
        System.out.println("Aplicació tancada.");
    }

    private static void escriure_BufferedWriter_Usuaris(String text) throws IOException {
        BufferedWriter g = new BufferedWriter(new FileWriter("fitxers/usuaris.txt"));
        try {
            if (text != null && !text.isEmpty()) {
                g.write(text);
                g.newLine();
            }
        } finally {
            g.close();
        }
    }

    private static void escriure_BufferedWriter_Maquines(String text) throws IOException {
        BufferedWriter g = new BufferedWriter(new FileWriter("fitxers/maquines.txt"));
        try {
            if (text != null && !text.isEmpty()) {
                g.write(text);
                g.newLine();
            }
        } finally {
            g.close();
        }
    }

    private static void escriure_BufferedWriter_Treballs(String text) throws IOException {
        BufferedWriter g = new BufferedWriter(new FileWriter("fitxers/treballs.txt"));
        try {
            if (text != null && !text.isEmpty()) {
                g.write(text);
                g.newLine();
            }
        } finally {
            g.close();
        }
    }

    private static int llegirEnter(String missatge) {
        System.out.print(missatge);
        int valor = teclat.nextInt();
        teclat.nextLine();
        return valor;
    }

    private static void mostrarMenu() {
        System.out.println("\n=======================================================");
        System.out.println("  TALLER DE FABRICACIÓ DIGITAL URV [" + dataHoraActual.format(FORMAT_DATA_HORA) + "]");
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

    private static void executarOpcio(
            int opcio,
            LlistaUsuaris usuaris,
            LlistaMaquines maquines,
            LlistaTreballs treballs) throws TallerException {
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
                opcio6DetallMaquina(maquines);
                break;
            case 7:
                opcio7DetallUsuari(usuaris);
                break;
            case 8:
                opcio8EnviarTreball(usuaris, maquines, treballs);
                break;
            case 9:
                opcio9CancellarTreball(treballs);
                break;
            case 10:
                opcio10IniciarSeguentTreball(maquines, treballs);
                break;
            case 11:
                opcio11FinalitzarTreballEnCurs(maquines, treballs);
                break;
            case 12:
                opcio12MostrarTreballsPendentsPerTipus(treballs);
                break;
            case 13:
                opcio13FacturaMensualUsuari(usuaris, treballs);
                break;
            case 14:
                opcio14RecaptacioEntreDates(treballs);
                break;
            case 15:
                opcio15HoresUsMaquinesEntreDates(maquines, treballs);
                break;
            case 16:
                opcio16UsuariMesHoresPerTipus(usuaris, treballs);
                break;
            case 17:
                opcio17Sortir();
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
    private static void opcio2MostrarLlistes(LlistaUsuaris usuaris, LlistaMaquines maquines, LlistaTreballs treballs) { }
    private static void opcio3AfegirImpressoraFilament(LlistaMaquines maquines) throws TallerException { }
    private static void opcio4AfegirImpressoraResina(LlistaMaquines maquines) throws TallerException { }
    private static void opcio5AfegirTalladoraLaser(LlistaMaquines maquines) throws TallerException { }
    private static void opcio6DetallMaquina(LlistaMaquines maquines) throws TallerException { }
    private static void opcio7DetallUsuari(LlistaUsuaris usuaris) throws TallerException { }
    private static void opcio8EnviarTreball(LlistaUsuaris usuaris, LlistaMaquines maquines, LlistaTreballs treballs) throws TallerException { }
    private static void opcio9CancellarTreball(LlistaTreballs treballs) throws TallerException { }
    private static void opcio10IniciarSeguentTreball(LlistaMaquines maquines, LlistaTreballs treballs) throws TallerException { }
    private static void opcio11FinalitzarTreballEnCurs(LlistaMaquines maquines, LlistaTreballs treballs) throws TallerException { }
    private static void opcio12MostrarTreballsPendentsPerTipus(LlistaTreballs treballs) { }
    private static void opcio13FacturaMensualUsuari(LlistaUsuaris usuaris, LlistaTreballs treballs) throws TallerException { }
    private static void opcio14RecaptacioEntreDates(LlistaTreballs treballs) throws TallerException { }
    private static void opcio15HoresUsMaquinesEntreDates(LlistaMaquines maquines, LlistaTreballs treballs) throws TallerException { }
    private static void opcio16UsuariMesHoresPerTipus(LlistaUsuaris usuaris, LlistaTreballs treballs) throws TallerException { }
    private static void opcio17Sortir() { System.out.println("Sortint de l'aplicació..."); }

}