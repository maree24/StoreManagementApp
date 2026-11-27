package gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class GlavniProzor {

	private JFrame frmProdavnica;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					GlavniProzor window = new GlavniProzor();
					window.frmProdavnica.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public GlavniProzor() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmProdavnica = new JFrame();
		frmProdavnica.setResizable(false);
		frmProdavnica.getContentPane().setFont(new Font("Stencil", Font.PLAIN, 11));
		frmProdavnica.setTitle("GlavniProzor");
		frmProdavnica.getContentPane().setBackground(new Color(244, 253, 255));
		frmProdavnica.getContentPane().setLayout(null);
		
		JLabel lvlDobroDosli = new JLabel("Dobro Došli");
		lvlDobroDosli.setFont(new Font("Stencil", Font.PLAIN, 34));
		lvlDobroDosli.setBounds(25, 11, 235, 36);
		frmProdavnica.getContentPane().add(lvlDobroDosli);
		
		JButton btnUnosKupca = new JButton("Unesite novog kupca");
		btnUnosKupca.setBackground(new Color(255, 255, 255));
		btnUnosKupca.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				DijalogUnosKupca duk = new DijalogUnosKupca();
				
				duk.setVisible(true);
			}
		});
		btnUnosKupca.setToolTipText("");
		btnUnosKupca.setFont(new Font("Stencil", Font.PLAIN, 22));
		btnUnosKupca.setBounds(172, 100, 420, 45);
		frmProdavnica.getContentPane().add(btnUnosKupca);
		frmProdavnica.setBackground(new Color(255, 255, 255));

		
		JButton btnUnosRacuna = new JButton("Unesite novi racun");
		btnUnosRacuna.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				DijalogUnosRacuna dur = new DijalogUnosRacuna();
				
				dur.setVisible(true);
			}
		});
		btnUnosRacuna.setBackground(new Color(255, 255, 255));
		btnUnosRacuna.setFont(new Font("Stencil", Font.PLAIN, 22));
		btnUnosRacuna.setBounds(172, 175, 420, 45);
		frmProdavnica.getContentPane().add(btnUnosRacuna);
		
		JButton btnBrisanjeKupca = new JButton("obrišite kupca");
		btnBrisanjeKupca.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				DijalogBrisanjeKupca dbk = new DijalogBrisanjeKupca();
				
				dbk.setVisible(true);
			}
		});
		btnBrisanjeKupca.setFont(new Font("Stencil", Font.PLAIN, 22));
		btnBrisanjeKupca.setBackground(new Color(255, 255, 255));
		btnBrisanjeKupca.setBounds(172, 258, 420, 45);
		frmProdavnica.getContentPane().add(btnBrisanjeKupca);
		
		JButton btnPrikazArtikala = new JButton("Prikaz artikala za kupca");
		btnPrikazArtikala.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				DijalogPrikazArtikala dpa = new DijalogPrikazArtikala();
				
				dpa.setVisible(true);
			}
		});
		btnPrikazArtikala.setFont(new Font("Stencil", Font.PLAIN, 22));
		btnPrikazArtikala.setBackground(new Color(255, 255, 255));
		btnPrikazArtikala.setBounds(171, 345, 421, 45);
		frmProdavnica.getContentPane().add(btnPrikazArtikala);
		
		
		frmProdavnica.setBounds(100, 100, 782, 471);
		frmProdavnica.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
}
