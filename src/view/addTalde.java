package view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.FlowLayout;

public class addTalde extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	public JTextField idtalde = new JTextField();
	public JTextField izenTalde = new JTextField();
	public JTextField herriTalde = new JTextField();
	public JButton taldeSortu = new JButton("Sortu Taldea");

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					addTalde frame = new addTalde();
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
	public addTalde() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		
		JLabel lblNewLabel = new JLabel("ID-a:");
		contentPane.add(lblNewLabel);
		
		idtalde = new JTextField();
		contentPane.add(idtalde);
		idtalde.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("Izena:");
		contentPane.add(lblNewLabel_1);
		
		izenTalde = new JTextField();
		contentPane.add(izenTalde);
		izenTalde.setColumns(10);
		
		JLabel lblNewLabel_2 = new JLabel("Herria:");
		contentPane.add(lblNewLabel_2);
		
		herriTalde = new JTextField();
		contentPane.add(herriTalde);
		herriTalde.setColumns(10);
		
		
		contentPane.add(taldeSortu);

	}

}
