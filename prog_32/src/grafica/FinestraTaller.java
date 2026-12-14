package grafica;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

import dades.*;

/**
 * Interfície gràfica principal en SWING per visualitzar l'estat del taller de fabricació digital.
 */
public class FinestraTaller extends JFrame {
    private static final long serialVersionUID = 1L;

    private static final Color COLOR_HEADER = new Color(33, 43, 54);
    private static final Color COLOR_FONS = new Color(244, 246, 248);
    private static final Color COLOR_LLIURE_BG = new Color(223, 247, 232);
    private static final Color COLOR_LLIURE_BORDER = new Color(46, 160, 67);
    private static final Color COLOR_TREBALLANT_BG = new Color(255, 240, 214);
    private static final Color COLOR_TREBALLANT_BORDER = new Color(217, 119, 6);
    private static final Color COLOR_SELECCIONAT = new Color(37, 99, 235);

    private LlistaMaquines llistaMaquines;
    private LlistaTreballs llistaTreballs;

    private JComboBox<String> comboTipus;
    private JComboBox<String> comboLaboratori;
    private JLabel lblComptador;
    private JPanel panellGraella;
    private JTextArea areaDetall;
    private String codiSeleccionat = null;

    /**
     * Constructor de la finestra gràfica del taller.
     * @param llistaMaquines Contenidor amb les màquines carregades.
     * @param llistaTreballs Contenidor amb els treballs carregats.
     */
    public FinestraTaller(LlistaMaquines llistaMaquines, LlistaTreballs llistaTreballs) {
        this.llistaMaquines = llistaMaquines;
        this.llistaTreballs = llistaTreballs;

        setTitle("ETSE URV · Gestió Visual del Taller de Fabricació Digital");
        setSize(1120, 680);
        setMinimumSize(new Dimension(900, 550));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(COLOR_FONS);
        setLayout(new BorderLayout(12, 12));

        inicialitzarCapcaleraIFiltres();
        inicialitzarCentreIDetall();
        actualitzarGraella();
    }

    /**
     * Crea la capçalera superior i la barra de filtres per tipus i laboratori.
     */
    private void inicialitzarCapcaleraIFiltres() {
        JPanel contenidorSuperior = new JPanel(new BorderLayout());

        JPanel banner = new JPanel(new BorderLayout());
        banner.setBackground(COLOR_HEADER);
        banner.setBorder(new EmptyBorder(12, 20, 12, 20));

        JLabel titol = new JLabel("TALLER DE FABRICACIÓ DIGITAL · MONITOR D'ESTAT");
        titol.setForeground(Color.WHITE);
        titol.setFont(new Font("SansSerif", Font.BOLD, 16));
        banner.add(titol, BorderLayout.WEST);

        lblComptador = new JLabel("Carregant màquines...");
        lblComptador.setForeground(new Color(180, 198, 214));
        lblComptador.setFont(new Font("SansSerif", Font.PLAIN, 13));
        banner.add(lblComptador, BorderLayout.EAST);

        contenidorSuperior.add(banner, BorderLayout.NORTH);

        JPanel barraFiltres = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        barraFiltres.setBackground(Color.WHITE);
        barraFiltres.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(218, 222, 228)));

        JLabel lblTipus = new JLabel("Tipus de màquina:");
        lblTipus.setFont(new Font("SansSerif", Font.BOLD, 12));
        barraFiltres.add(lblTipus);

        String[] tipusOpcions = {"Tots", "FILAMENT", "RESINA", "LASER"};
        comboTipus = new JComboBox<>(tipusOpcions);
        comboTipus.setBackground(Color.WHITE);
        barraFiltres.add(comboTipus);

        JLabel lblLab = new JLabel("Laboratori:");
        lblLab.setFont(new Font("SansSerif", Font.BOLD, 12));
        barraFiltres.add(lblLab);

        comboLaboratori = new JComboBox<>();
        comboLaboratori.setBackground(Color.WHITE);
        comboLaboratori.addItem("Tots");
        carregarLaboratorisUnics();
        barraFiltres.add(comboLaboratori);

        JButton btnNetejar = new JButton("Restablir filtres");
        btnNetejar.setFocusPainted(false);
        btnNetejar.setBackground(new Color(235, 238, 242));
        btnNetejar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnNetejar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                comboTipus.setSelectedIndex(0);
                comboLaboratori.setSelectedIndex(0);
            }
        });
        barraFiltres.add(btnNetejar);

        barraFiltres.add(new JLabel("    |    Estat: "));
        barraFiltres.add(crearEtiquetaLlegenda("Lliure", COLOR_LLIURE_BG, COLOR_LLIURE_BORDER));
        barraFiltres.add(crearEtiquetaLlegenda("Treballant", COLOR_TREBALLANT_BG, COLOR_TREBALLANT_BORDER));

        ActionListener filtreListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                actualitzarGraella();
            }
        };
        comboTipus.addActionListener(filtreListener);
        comboLaboratori.addActionListener(filtreListener);

        contenidorSuperior.add(barraFiltres, BorderLayout.SOUTH);
        add(contenidorSuperior, BorderLayout.NORTH);
    }

    /**
     * Crea una etiqueta visual per a la llegenda d'estats.
     */
    private JLabel crearEtiquetaLlegenda(String text, Color fons, Color vora) {
        JLabel lbl = new JLabel("  " + text + "  ");
        lbl.setOpaque(true);
        lbl.setBackground(fons);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 11));
        lbl.setBorder(BorderFactory.createLineBorder(vora, 1));
        return lbl;
    }

    /**
     * Omple el desplegable de laboratoris sense duplicats a partir de les màquines carregades.
     */
    private void carregarLaboratorisUnics() {
        for (int i = 0; i < llistaMaquines.getNumMaquines(); i++) {
            Maquina m = llistaMaquines.getMaquina(i);
            if (m != null && m.getLaboratori() != null) {
                String lab = m.getLaboratori();
                boolean existeix = false;
                for (int j = 0; j < comboLaboratori.getItemCount(); j++) {
                    if (comboLaboratori.getItemAt(j).equalsIgnoreCase(lab)) {
                        existeix = true;
                    }
                }
                if (!existeix) {
                    comboLaboratori.addItem(lab);
                }
            }
        }
    }

    /**
     * Inicialitza la graella central de màquines i el panell lateral de detalls.
     */
    private void inicialitzarCentreIDetall() {
        JPanel wrapperGraella = new JPanel(new BorderLayout());
        wrapperGraella.setBackground(COLOR_FONS);

        panellGraella = new JPanel(new GridLayout(0, 3, 14, 14));
        panellGraella.setBackground(COLOR_FONS);
        panellGraella.setBorder(new EmptyBorder(12, 12, 12, 12));
        wrapperGraella.add(panellGraella, BorderLayout.NORTH);

        JScrollPane scrollGraella = new JScrollPane(wrapperGraella);
        scrollGraella.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(0, 12, 12, 0),
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(new Color(200, 205, 212)),
                        " Màquines del Taller (Fes clic en una targeta per veure la cua) ",
                        TitledBorder.LEFT, TitledBorder.TOP,
                        new Font("SansSerif", Font.BOLD, 12), COLOR_HEADER)));
        scrollGraella.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollGraella, BorderLayout.CENTER);

        areaDetall = new JTextArea();
        areaDetall.setEditable(false);
        areaDetall.setLineWrap(true);
        areaDetall.setWrapStyleWord(true);
        areaDetall.setBackground(Color.WHITE);
        areaDetall.setFont(new Font("Consolas", Font.PLAIN, 13));
        areaDetall.setBorder(new EmptyBorder(12, 12, 12, 12));
        areaDetall.setText("Cap màquina seleccionada.\n\n"
                + "Fes clic sobre qualsevol targeta de\n"
                + "l'esquerra per inspeccionar:\n"
                + " • Especificacions tècniques\n"
                + " • Treball en curs actual\n"
                + " • Cua de treballs pendents\n"
                + " • Temps d'espera estimat");

        JScrollPane scrollDetall = new JScrollPane(areaDetall);
        scrollDetall.setPreferredSize(new Dimension(370, 0));
        scrollDetall.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(0, 0, 12, 12),
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(new Color(200, 205, 212)),
                        " Inspecció de Màquina i Cua de Treballs ",
                        TitledBorder.LEFT, TitledBorder.TOP,
                        new Font("SansSerif", Font.BOLD, 12), COLOR_HEADER)));
        add(scrollDetall, BorderLayout.EAST);
    }

    /**
     * Reconstrueix les caselles de la graella aplicant els filtres seleccionats.
     */
    private void actualitzarGraella() {
        panellGraella.removeAll();

        String tipusSel = (String) comboTipus.getSelectedItem();
        String labSel = (String) comboLaboratori.getSelectedItem();

        int mostrades = 0;
        int lliures = 0;
        int treballant = 0;

        for (int i = 0; i < llistaMaquines.getNumMaquines(); i++) {
            Maquina m = llistaMaquines.getMaquina(i);
            if (m != null && compleixFiltres(m, tipusSel, labSel)) {
                boolean estaTreballant = (llistaTreballs.cercarEnCursMaquina(m.getCodi()) != null);
                if (estaTreballant) {
                    treballant++;
                } else {
                    lliures++;
                }
                mostrades++;

                JButton btnCasella = crearCasellaMaquina(m, estaTreballant);
                panellGraella.add(btnCasella);
            }
        }

        lblComptador.setText("Mostrant " + mostrades + " màquines   |   Lliures: " + lliures + "   |   Treballant: " + treballant);

        panellGraella.revalidate();
        panellGraella.repaint();
    }

    /**
     * Comprova si una màquina passa els filtres de tipus i laboratori.
     */
    private boolean compleixFiltres(Maquina m, String tipus, String lab) {
        boolean passaTipus = false;
        if (tipus.equals("Tots")) {
            passaTipus = true;
        } else if (tipus.equals("FILAMENT") && m instanceof ImpressoraFilament) {
            passaTipus = true;
        } else if (tipus.equals("RESINA") && m instanceof ImpressoraResina) {
            passaTipus = true;
        } else if (tipus.equals("LASER") && m instanceof TalladoraLaser) {
            passaTipus = true;
        }

        boolean passaLab = lab.equals("Tots") || m.getLaboratori().equalsIgnoreCase(lab);
        return passaTipus && passaLab;
    }

    /**
     * Crea una targeta visual (JButton) per a una màquina, pintada segons si treballa o està lliure.
     */
    private JButton crearCasellaMaquina(final Maquina m, boolean treballant) {
        int numPendents = 0;
        for (int i = 0; i < llistaTreballs.getNElem(); i++) {
            Treball t = llistaTreballs.getTreball(i);
            if (t != null && t.getMaquina().getCodi().equalsIgnoreCase(m.getCodi())
                    && t.getEstat().equalsIgnoreCase("pendent")) {
                numPendents++;
            }
        }

        String etiquetaTipus = obtenirEtiquetaTipus(m);
        String estatText = treballant ? "EN EXECUCIÓ" : "DISPONIBLE";

        String textHtml = "<html><div style='text-align:center; padding:4px;'>"
                + "<span style='font-size:9px; color:#555555;'>" + etiquetaTipus + " · " + m.getLaboratori() + "</span><br>"
                + "<span style='font-size:15px; font-weight:bold; color:#1a202c;'>" + m.getCodi() + "</span><br>"
                + "<span style='font-size:11px; color:#2d3748;'>" + m.getModel() + "</span><br><br>"
                + "<span style='font-size:10px; font-weight:bold;'>" + estatText + "</span><br>"
                + "<span style='font-size:11px;'>Treballs pendents: <b>" + numPendents + "</b></span>"
                + "</div></html>";

        JButton btn = new JButton(textHtml);
        btn.setHorizontalAlignment(SwingConstants.CENTER);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(190, 130));

        Color colorFons = treballant ? COLOR_TREBALLANT_BG : COLOR_LLIURE_BG;
        Color colorVora = treballant ? COLOR_TREBALLANT_BORDER : COLOR_LLIURE_BORDER;
        btn.setBackground(colorFons);

        boolean esSeleccionada = (codiSeleccionat != null && codiSeleccionat.equalsIgnoreCase(m.getCodi()));
        Border voraExterior = esSeleccionada
                ? BorderFactory.createLineBorder(COLOR_SELECCIONAT, 3)
                : BorderFactory.createLineBorder(colorVora, 2);
        btn.setBorder(BorderFactory.createCompoundBorder(voraExterior, new EmptyBorder(6, 6, 6, 6)));

        btn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                codiSeleccionat = m.getCodi();
                actualitzarGraella();
                mostrarDetallMaquina(m);
            }
        });

        return btn;
    }

    /**
     * Retorna l'etiqueta textual del tipus de màquina.
     */
    private String obtenirEtiquetaTipus(Maquina m) {
        String tipus = "MÀQUINA";
        if (m instanceof ImpressoraFilament) {
            tipus = "FILAMENT";
        } else if (m instanceof ImpressoraResina) {
            tipus = "RESINA";
        } else if (m instanceof TalladoraLaser) {
            tipus = "TALL LÀSER";
        }
        return tipus;
    }

    /**
     * Mostra al panell lateral les especificacions, el treball en curs i els treballs pendents amb espera.
     */
    private void mostrarDetallMaquina(Maquina m) {
        StringBuilder sb = new StringBuilder();
        sb.append("MÀQUINA: ").append(m.getCodi()).append(" - ").append(m.getModel()).append("\n");
        sb.append("Tipus: ").append(obtenirEtiquetaTipus(m)).append(" | Lab: ").append(m.getLaboratori()).append("\n");

        if (m instanceof ImpressoraFilament) {
            ImpressoraFilament f = (ImpressoraFilament) m;
            sb.append("Volum màx: ").append(f.getampladaMax()).append("x")
              .append(f.getprofunditatMax()).append("x").append(f.getalcadaMax()).append(" mm\n");
        } else if (m instanceof ImpressoraResina) {
            ImpressoraResina r = (ImpressoraResina) m;
            sb.append("Tanc: ").append(r.getcapacitat_tanc_ml()).append(" ml | Resolució: ")
              .append(r.getresolucio_micres()).append(" µm\n");
        } else if (m instanceof TalladoraLaser) {
            TalladoraLaser l = (TalladoraLaser) m;
            sb.append("Potència: ").append(l.getpotencia_W()).append(" W | Àrea: ")
              .append(l.getamplada_treball()).append("x").append(l.getprofunditat_treball()).append(" mm\n");
        }

        sb.append("=========================================\n\n");

        Treball enCurs = llistaTreballs.cercarEnCursMaquina(m.getCodi());
        double tempsEsperaAcumulat = 0.0;

        sb.append("[ TREBALL EN CURS ]\n");
        if (enCurs != null) {
            tempsEsperaAcumulat += enCurs.getDuradaHores();
            sb.append(" • Codi: ").append(enCurs.getCodi()).append("\n")
              .append(" • Usuari: ").append(enCurs.getUsuari().getNom())
              .append(" (@").append(enCurs.getUsuari().getAlias()).append(")\n")
              .append(" • Durada estimada: ").append(enCurs.getDuradaHores()).append(" h\n\n");
        } else {
            sb.append(" Cap treball en execució (Màquina lliure)\n\n");
        }

        sb.append("[ CUA DE TREBALLS PENDENTS ]\n");
        int comptadorPendents = 0;
        for (int i = 0; i < llistaTreballs.getNElem(); i++) {
            Treball t = llistaTreballs.getTreball(i);
            if (t != null && t.getMaquina().getCodi().equalsIgnoreCase(m.getCodi())
                    && t.getEstat().equalsIgnoreCase("pendent")) {
                comptadorPendents++;
                sb.append(comptadorPendents).append(". Treball ").append(t.getCodi())
                  .append(" (@").append(t.getUsuari().getAlias()).append(")\n")
                  .append("   Durada: ").append(t.getDuradaHores()).append(" h")
                  .append(" | Temps d'espera: ").append(tempsEsperaAcumulat).append(" h\n\n");
                tempsEsperaAcumulat += t.getDuradaHores();
            }
        }

        if (comptadorPendents == 0) {
            sb.append(" No hi ha cap treball en cua d'espera.\n");
        } else {
            sb.append("-----------------------------------------\n");
            sb.append("Càrrega total acumulada: ").append(tempsEsperaAcumulat).append(" hores\n");
        }

        areaDetall.setText(sb.toString());
        areaDetall.setCaretPosition(0);
    }
}