package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import crud.KupacCrud;
import crud.RacunCrud;
import crud.ZaposleniCrud;
import model.Kupac;
import model.Racun;
import model.Zaposleni;

public class DijalogUnosRacuna extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	
	private KupacCrud kc = new KupacCrud();
	private ZaposleniCrud zc = new ZaposleniCrud();
	private RacunCrud rc = new RacunCrud();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			DijalogUnosRacuna dialog = new DijalogUnosRacuna();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public DijalogUnosRacuna() {
		setTitle("Unos Racuna");
		setResizable(false);
		setBounds(100, 100, 641, 335);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(new Color(244, 253, 255));
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel lblNewLabel = new JLabel("Unos racuna");
			lblNewLabel.setFont(new Font("Stencil", Font.PLAIN, 25));
			lblNewLabel.setBounds(10, 11, 200, 38);
			contentPanel.add(lblNewLabel);
		}
		{
			JLabel lvlKupac = new JLabel("Izaberite Kupca:");
			lvlKupac.setFont(new Font("Gadugi", Font.PLAIN, 22));
			lvlKupac.setBounds(10, 72, 200, 32);
			contentPanel.add(lvlKupac);
		}
		{
			JLabel lblZaposleni = new JLabel("Izaberite Zaposlenog:");
			lblZaposleni.setFont(new Font("Gadugi", Font.PLAIN, 22));
			lblZaposleni.setBounds(10, 137, 239, 32);
			contentPanel.add(lblZaposleni);
		}
		
		JComboBox combobKupac = new JComboBox();
		combobKupac.setBounds(243, 82, 251, 22);
		contentPanel.add(combobKupac);
		
		JComboBox combobZaposleni = new JComboBox();
		combobZaposleni.setBounds(243, 147, 251, 22);
		contentPanel.add(combobZaposleni);
		
		List<Kupac> kupci = kc.listaKupaca();
		List<Zaposleni> zaposleni = zc.listaZaposlenih();
		
		for (Kupac k : kupci)
			combobKupac.addItem(k);
		
		for (Zaposleni z : zaposleni)
			combobZaposleni.addItem(z);
		
		combobKupac.setSelectedItem(null);
		combobZaposleni.setSelectedItem(null);
		
		JButton btnIzborArtikala = new JButton("Izaberite Artikle");
		btnIzborArtikala.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Kupac k = (Kupac) combobKupac.getSelectedItem();
				Zaposleni z = (Zaposleni) combobZaposleni.getSelectedItem();
				
				Racun r = new Racun(new Date(), k, z);
				
				if (k == null || z == null) {
					JOptionPane.showMessageDialog(btnIzborArtikala, "Morate odabrati i kupca i zaposlenog", "Greška", JOptionPane.ERROR_MESSAGE);
				}
				else if (rc.insertRacun(r)) {
					
					DijalogIzborArtikala dia = new DijalogIzborArtikala(r);
					dia.setVisible(true);
				}
				else {
					JOptionPane.showMessageDialog(btnIzborArtikala, "Došlo je do greške", "Greška", JOptionPane.ERROR_MESSAGE);
				}
				
			}
		});
		btnIzborArtikala.setFont(new Font("Gadugi", Font.PLAIN, 22));
		btnIzborArtikala.setBounds(10, 200, 200, 22);
		contentPanel.add(btnIzborArtikala);
		
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton btnZavrsi = new JButton("Završi");
				btnZavrsi.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						
						setVisible(false);
					}
				});
				btnZavrsi.setActionCommand("OK");
				buttonPane.add(btnZavrsi);
				getRootPane().setDefaultButton(btnZavrsi);
			}
		}
	}
}
