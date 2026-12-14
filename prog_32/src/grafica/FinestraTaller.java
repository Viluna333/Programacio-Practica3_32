package grafica;

import java.awt.BorderLayout;
import java.awt.Color;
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

import dades.*;

/**
 * Interfície gràfica principal en SWING per visualitzar l'estat del taller de fabricació digital.
 */
public class FinestraTaller extends JFrame {
    private static final long serialVersionUID = 1L;

    private LlistaMaquines llistaMaquines;
    private LlistaTreballs llistaTreballs;

    private JComboBox<String> comboTipus;
    private JComboBox<String> comboLaboratori;
    private JPanel panellGraella;
    private JTextArea areaDetall;

    /**
     * Constructor de la finestra gràfica del taller.
     * @param llistaMaquines Contenidor amb les màquines carregades.
     * @param llistaTreballs Contenidor amb els treballs carregats.
     */
    public FinestraTaller(LlistaMaquines llistaMaquines, LlistaTreballs llistaTreballs) {
        this.llistaMaquines = llistaMaquines;
        this.llistaTreballs = llistaTreballs;

        setTitle("Estat del Taller 3D - Fabricació Digital");
        setSize(950, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        inicialitzarFiltres();
        inicialitzarCentreIDetall();
        actualitzarGraella();
    }
}