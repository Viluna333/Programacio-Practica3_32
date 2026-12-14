package consola;

import dades.*;
import aplicacio.*;
import excepcions.TallerException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class AppConsola {
    private static final DateTimeFormatter FORMAT_DATA_HORA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final Scanner teclat;
    private LocalDateTime dataHoraActual;

    public AppConsola() {
        this.teclat = new Scanner(System.in);
        this.dataHoraActual = LocalDateTime.now();
    }

    public AppConsola(Scanner teclat, LocalDateTime dataHoraInicial) {
        this.teclat = (teclat != null) ? teclat : new Scanner(System.in);
        this.dataHoraActual = (dataHoraInicial != null) ? dataHoraInicial : LocalDateTime.now();
    }

    public LocalDateTime getDataHoraActual() {
        return dataHoraActual;
    }

    public void executar(LlistaUsuaris usuaris, LlistaMaquines maquines, LlistaTreballs treballs) {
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
            } catch (IllegalArgumentException | LlistaPlenaException | ElementRepetitException e) {
                System.out.println("Error de dades: " + e.getMessage());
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

    private void executarOpcio(
            int opcio,
            LlistaUsuaris usuaris,
            LlistaMaquines maquines,
            LlistaTreballs treballs)
            throws TallerException, LlistaPlenaException, ElementRepetitException {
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

    private void opcio1IndicarDataHora() {
        String entrada = llegirText("Introdueix la nova data i hora (dd/MM/yyyy HH:mm): ");
        dataHoraActual = LocalDateTime.parse(entrada, FORMAT_DATA_HORA);
        System.out.println("Data i hora actualitzades: " + dataHoraActual.format(FORMAT_DATA_HORA));
    }

    private void opcio2MostrarLlistes(LlistaUsuaris usuaris, LlistaMaquines maquines, LlistaTreballs treballs) {
        System.out.println("\n--- MÀQUINES (" + maquines.getNumMaquines() + ") ---");
        for (int i = 0; i < maquines.getNumMaquines(); i++) {
            Maquina m = maquines.getMaquina(i);
            if (m != null) {
                System.out.println(m);
            }
        }
        System.out.println("\n--- USUARIS ---");
        System.out.println(usuaris);
        System.out.println("\n--- TREBALLS ---");
        System.out.println(treballs);
    }

    private void opcio3AfegirImpressoraFilament(LlistaMaquines maquines)
            throws LlistaPlenaException, ElementRepetitException {
        String codi = llegirText("Codi: ");
        String model = llegirText("Model: ");
        String lab = llegirText("Laboratori: ");
        double amplada = llegirDouble("Amplada màxima (mm): ");
        double profunditat = llegirDouble("Profunditat màxima (mm): ");
        double alcada = llegirDouble("Alçada màxima (mm): ");
        double diametre = llegirDouble("Diàmetre filament (mm): ");

        ImpressoraFilament nova = new ImpressoraFilament(
                codi, model, lab, amplada, profunditat, alcada, diametre);
        maquines.afegirMaquina(nova);
        System.out.println("OK -> Impressora de filament afegida.");
    }

    private void opcio4AfegirImpressoraResina(LlistaMaquines maquines)
            throws LlistaPlenaException, ElementRepetitException {
        String codi = llegirText("Codi: ");
        String model = llegirText("Model: ");
        String lab = llegirText("Laboratori: ");
        double capacitat = llegirDouble("Capacitat del tanc (ml): ");
        double resolucio = llegirDouble("Resolució (micres): ");

        ImpressoraResina nova = new ImpressoraResina(codi, model, lab, capacitat, resolucio);
        maquines.afegirMaquina(nova);
        System.out.println("OK -> Impressora de resina afegida.");
    }

    private void opcio5AfegirTalladoraLaser(LlistaMaquines maquines)
            throws LlistaPlenaException, ElementRepetitException {
        String codi = llegirText("Codi: ");
        String model = llegirText("Model: ");
        String lab = llegirText("Laboratori: ");
        double potencia = llegirDouble("Potència (W): ");
        double amplada = llegirDouble("Amplada de treball (mm): ");
        double profunditat = llegirDouble("Profunditat de treball (mm): ");

        TalladoraLaser nova = new TalladoraLaser(codi, model, lab, potencia, amplada, profunditat);
        maquines.afegirMaquina(nova);
        System.out.println("OK -> Talladora làser afegida.");
    }

    private void opcio6DetallMaquina(LlistaMaquines maquines) throws TallerException {
        String codi = llegirText("Codi de la màquina: ");
        Maquina m = maquines.buscarMaquina(codi);
        if (m == null) {
            System.out.println("No s'ha trobat cap màquina amb el codi '" + codi + "'.");
            return;
        }
        System.out.println(m);
    }

    private void opcio7DetallUsuari(LlistaUsuaris usuaris) throws TallerException {
        String alias = llegirText("Àlies de l'usuari: ");
        System.out.println("Cercant usuari '" + alias + "'...");
    }

    private void opcio8EnviarTreball(LlistaUsuaris usuaris, LlistaMaquines maquines, LlistaTreballs treballs)
            throws TallerException {
        System.out.println("Opció 8 pendent de connectar amb LlistaTreballs.");
    }

    private void opcio9CancellarTreball(LlistaTreballs treballs) throws TallerException {
        System.out.println("Opció 9 pendent de connectar amb LlistaTreballs.");
    }

    private void opcio10IniciarSeguentTreball(LlistaMaquines maquines, LlistaTreballs treballs)
            throws TallerException {
        System.out.println("Opció 10 pendent de connectar amb LlistaTreballs.");
    }

    private void opcio11FinalitzarTreballEnCurs(LlistaMaquines maquines, LlistaTreballs treballs)
            throws TallerException {
        System.out.println("Opció 11 pendent de connectar amb LlistaTreballs.");
    }

    private void opcio12MostrarTreballsPendentsPerTipus(LlistaTreballs treballs) {
        System.out.println("Opció 12 pendent de connectar amb LlistaTreballs.");
    }

    private void opcio13FacturaMensualUsuari(LlistaUsuaris usuaris, LlistaTreballs treballs)
            throws TallerException {
        System.out.println("Opció 13 pendent de connectar amb LlistaTreballs.");
    }

    private void opcio14RecaptacioEntreDates(LlistaTreballs treballs) throws TallerException {
        System.out.println("Opció 14 pendent de connectar amb LlistaTreballs.");
    }

    private void opcio15HoresUsMaquinesEntreDates(LlistaMaquines maquines, LlistaTreballs treballs)
            throws TallerException {
        System.out.println("Opció 15 pendent de connectar amb LlistaTreballs.");
    }

    private void opcio16UsuariMesHoresPerTipus(LlistaUsuaris usuaris, LlistaTreballs treballs)
            throws TallerException {
        System.out.println("Opció 16 pendent de connectar amb LlistaTreballs.");
    }

    private void opcio17Sortir() {
        System.out.println("Sortint de l'aplicació...");
    }

    private String llegirText(String missatge) {
        System.out.print(missatge);
        return teclat.nextLine().trim();
    }

    private int llegirEnter(String missatge) {
        System.out.print(missatge);
        String linia = teclat.nextLine().trim();
        return Integer.parseInt(linia);
    }

    private double llegirDouble(String missatge) {
        System.out.print(missatge);
        String linia = teclat.nextLine().trim().replace(',', '.');
        return Double.parseDouble(linia);
    }
}