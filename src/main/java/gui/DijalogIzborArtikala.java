package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import crud.ArtikalCrud;
import crud.RacunCrud;
import model.Artikal;
import model.Racun;

public class DijalogIzborArtikala extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTextField txtFKolicina;
	
	private ArtikalCrud ac = new ArtikalCrud();
	private RacunCrud rc = new RacunCrud();

	/**
	 * Launch the application.
	 */
//	public static void main(String[] args) {
//		try {
//			DijalogIzborArtikala dialog = new DijalogIzborArtikala();
//			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
//			dialog.setVisible(true);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}

	/**
	 * Create the dialog.
	 */
	public DijalogIzborArtikala(Racun racun) {
		setBounds(100, 100, 537, 281);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(new Color(244, 253, 255));
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel lvlUnosArtikala = new JLabel("Unos Artikala");
			lvlUnosArtikala.setFont(new Font("Stencil", Font.PLAIN, 24));
			lvlUnosArtikala.setBounds(10, 11, 201, 33);
			contentPanel.add(lvlUnosArtikala);
		}
		{
			JLabel lvlIzaberiteArtikal = new JLabel("Izaberite Artikal:");
			lvlIzaberiteArtikal.setFont(new Font("Gadugi", Font.PLAIN, 20));
			lvlIzaberiteArtikal.setBounds(10, 68, 189, 23);
			contentPanel.add(lvlIzaberiteArtikal);
		}
		
		
		JComboBox<Artikal> comboBIzborArtikla;
		
		{
			comboBIzborArtikla = new JComboBox<Artikal>();
			comboBIzborArtikla.setBounds(181, 73, 219, 22);
			contentPanel.add(comboBIzborArtikla);
			
			List<Artikal> artikli = ac.listaArtikala();
			
			for (Artikal a : artikli)
				comboBIzborArtikla.addItem(a);
			
			comboBIzborArtikla.setSelectedItem(null);
		}
		{
			JLabel lblIzaberiteKolicinu = new JLabel("Izaberite Kolicinu:");
			lblIzaberiteKolicinu.setFont(new Font("Gadugi", Font.PLAIN, 20));
			lblIzaberiteKolicinu.setBounds(10, 122, 189, 23);
			contentPanel.add(lblIzaberiteKolicinu);
		}
		{
			txtFKolicina = new JTextField();
			txtFKolicina.setBounds(181, 128, 95, 20);
			contentPanel.add(txtFKolicina);
			txtFKolicina.setColumns(10);
		}
		{
			JButton btnDodajUKorpu = new JButton("Dodaj u korpu");
			btnDodajUKorpu.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					
					Artikal a = (Artikal) comboBIzborArtikla.getSelectedItem();
					int kolicina;
					
					try {
						
						kolicina = Integer.parseInt(txtFKolicina.getText().trim());
					}
					catch (Exception exc) {
						kolicina = -1;
					}
					
					if (a == null)
						JOptionPane.showMessageDialog(btnDodajUKorpu, "Morate odabrati artikal!", "Greška", JOptionPane.ERROR_MESSAGE);
					else if (kolicina == -1)
						JOptionPane.showMessageDialog(btnDodajUKorpu, "Morate uneti broj > 0 za količinu!", "Greška", JOptionPane.ERROR_MESSAGE);
					else if (rc.insertStavka(kolicina, a, racun))
						JOptionPane.showMessageDialog(btnDodajUKorpu, "Uspešno dodato u korpu", "Uspešno", JOptionPane.INFORMATION_MESSAGE);
					else
						JOptionPane.showMessageDialog(btnDodajUKorpu, "Došlo je do greške!", "Greška", JOptionPane.ERROR_MESSAGE);
					
					comboBIzborArtikla.setSelectedItem(null);
					txtFKolicina.setText("");
				}
			});
			btnDodajUKorpu.setFont(new Font("Gadugi", Font.PLAIN, 16));
			btnDodajUKorpu.setBounds(10, 170, 170, 23);
			contentPanel.add(btnDodajUKorpu);
		}
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton btnZavrsiUnos = new JButton("Završi unos artikala");
				btnZavrsiUnos.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						
						rc.izracunajTotal(racun);
						setVisible(false);
					}
				});
				btnZavrsiUnos.setActionCommand("OK");
				buttonPane.add(btnZavrsiUnos);
				getRootPane().setDefaultButton(btnZavrsiUnos);
			}
		}
	}

}
