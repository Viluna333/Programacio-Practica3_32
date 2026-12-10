package aplicacio;

import consola.AppConsola;
import dades.LlistaMaquines;
import dades.LlistaTreballs;
import dades.LlistaUsuaris;
import excepcions.TallerException;
import grafica.AppGrafica;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    private static final String FITXER_USUARIS = "fitxers/usuaris.txt";
    private static final String FITXER_MAQUINES = "fitxers/maquines.txt";
    private static final String FITXER_TREBALLS = "fitxers/treballs.txt";
    private static final DateTimeFormatter FORMAT_DATA_HORA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    private LocalDateTime dataHoraActual;
    private final Scanner teclat;

    public static void main(String[] args) {
        LlistaUsuaris usuaris = new LlistaUsuaris();
        LlistaMaquines maquines = new LlistaMaquines();
        LlistaTreballs treballs = new LlistaTreballs();
       
        carregarDadesInicials(usuaris, maquines, treballs);
        iniciarInterficie(usuaris, maquines, treballs);
        tancarAplicacio(usuaris, maquines, treballs);
    }
    public void iniciar() {
        int opcio = 0;
        do {
            mostrarMenu();
            try {
                opcio = llegirEnter("Tria una opció (1-17): ");
                executarOpcio(opcio);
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

    private void mostrarMenu() {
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

    private void executarOpcio(int opcio) throws TallerException {
        switch (opcio) {
            case 1 -> opcio1IndicarDataHora();
            case 2 -> opcio2MostrarLlistes();
            case 3 -> opcio3AfegirImpressoraFilament();
            case 4 -> opcio4AfegirImpressoraResina();
            case 5 -> opcio5AfegirTalladoraLaser();
            case 6 -> opcio6DetallMaquina();
            case 7 -> opcio7DetallUsuari();
            case 8 -> opcio8EnviarTreball();
            case 9 -> opcio9CancellarTreball();
            case 10 -> opcio10IniciarSeguentTreball();
            case 11 -> opcio11FinalitzarTreballEnCurs();
            case 12 -> opcio12MostrarTreballsPendentsPerTipus();
            case 13 -> opcio13FacturaMensualUsuari();
            case 14 -> opcio14RecaptacioEntreDates();
            case 15 -> opcio15HoresUsMaquinesEntreDates();
            case 16 -> opcio16UsuariMesHoresPerTipus();
            case 17 -> opcio17Sortir();
            default -> System.out.println("Opció no vàlida. Tria un número entre 1 i 17.");
        }
    }
}
