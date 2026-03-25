package view;

import java.awt.Dimension; // Añadimos esto para darle tamaño al JScrollPane
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable; // Importamos JTable en lugar de JTextArea

public class LeihoNagusia extends JFrame {

        public JButton btnJokalariak = new JButton("1 - Jokalariak ikusi");
        public JButton btnTaldeak = new JButton("2 - Taldeak ikusi");
        public JButton btnaddJokalariak = new JButton("3 - Jokalari bat gehitu");
        public JButton btnaddTaldeak = new JButton("4 - Talde bat gehitu");
        public JButton btnJokalariaBilatu = new JButton("5 - Jokalaria erakutsi NAN-a emanda");
        public JButton btnIrten = new JButton("7 - IRTEERA");

        // 1. CAMBIO: Sustituimos el JTextArea por un JTable llamado "taula"
        public JTable taula = new JTable();

        public LeihoNagusia() {

            setTitle("Futbol Kudeaketa - MVC");
            setSize(600, 500); // Lo he hecho un poco más grande para que quepa bien la tabla
            setDefaultCloseOperation(EXIT_ON_CLOSE);

            JPanel panela = new JPanel();

            panela.add(btnJokalariak);
            panela.add(btnTaldeak);
            panela.add(btnaddJokalariak);
            panela.add(btnaddTaldeak);
            panela.add(btnJokalariaBilatu);
            panela.add(btnIrten);
            
            // 2. CAMBIO: Quitamos testuEremua.setEditable(false);

            // 3. CAMBIO: Creamos el JScrollPane con la tabla dentro y le damos tamaño
            JScrollPane scrollPane = new JScrollPane(taula);
            scrollPane.setPreferredSize(new Dimension(550, 300));
            panela.add(scrollPane);

            getContentPane().add(panela);
            setVisible(true);
        }

}