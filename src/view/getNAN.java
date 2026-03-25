package view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JButton;

public class getNAN extends JFrame {
	public JTextField NanField = new JTextField();
	public JButton btnBilatuByNAN = new JButton("Bilatu");
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					getNAN frame = new getNAN();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public getNAN() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 286, 128);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		
		JLabel lblNewLabel = new JLabel("Sartu Futbolariaren NAN-a: ");
		contentPane.add(lblNewLabel);
		
		contentPane.add(NanField);
		NanField.setColumns(10);
		
		
		contentPane.add(btnBilatuByNAN);

	}

}
