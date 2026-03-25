package view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JButton;

public class addFutbolista extends JFrame {

	private static final long serialVersionUID = 1L;
	public JPanel contentPane;
	public JTextField nameField = new JTextField();
	public JTextField nanField = new JTextField();
	public JTextField abizenField = new JTextField();
	public JTextField soldataField = new JTextField();
	public JTextField idtTaldeField = new JTextField();
	public JButton btnSortu = new JButton("Sortu");

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					addFutbolista frame = new addFutbolista();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public addFutbolista() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		
		JLabel a = new JLabel("NAN:");
		contentPane.add(a);
		
		nanField = new JTextField();
		contentPane.add(nanField);
		nanField.setColumns(10);
		
		JLabel b = new JLabel("Izena:");
		contentPane.add(b);
		
		nameField = new JTextField();
		contentPane.add(nameField);
		nameField.setColumns(10);
		
		JLabel c = new JLabel("Abizena:");
		contentPane.add(c);
		
		abizenField = new JTextField();
		contentPane.add(abizenField);
		abizenField.setColumns(10);
		
		JLabel d = new JLabel("Soldata:");
		contentPane.add(d);
		
		soldataField = new JTextField();
		contentPane.add(soldataField);
		soldataField.setColumns(10);
		
		JLabel e = new JLabel("Talde ID:");
		contentPane.add(e);
		
		idtTaldeField = new JTextField();
		contentPane.add(idtTaldeField);
		idtTaldeField.setColumns(10);
		
		contentPane.add(btnSortu);

	}

}
