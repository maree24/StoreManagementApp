package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.ComboBoxEditor;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import crud.KupacCrud;
import model.Kupac;

public class DijalogBrisanjeKupca extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	
	private KupacCrud kc = new KupacCrud();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			DijalogBrisanjeKupca dialog = new DijalogBrisanjeKupca();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public DijalogBrisanjeKupca() {
		setTitle("Brisanje Kupca");
		setResizable(false);
		setModal(true);
		setBounds(100, 100, 464, 204);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(new Color(244, 253, 255));
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel lblBrisanjeKupca = new JLabel("Brisanje kupca");
			lblBrisanjeKupca.setFont(new Font("Stencil", Font.PLAIN, 22));
			lblBrisanjeKupca.setBounds(10, 11, 206, 32);
			contentPanel.add(lblBrisanjeKupca);
		}
		{
			JLabel lblOdabirKupca = new JLabel("Odaberite kupca:");
			lblOdabirKupca.setFont(new Font("Gadugi", Font.PLAIN, 18));
			lblOdabirKupca.setBounds(10, 65, 153, 32);
			contentPanel.add(lblOdabirKupca);
		}
		
		JComboBox<Kupac> combobOdabirKupca;
		{
			combobOdabirKupca = new JComboBox<Kupac>();
			combobOdabirKupca.setBounds(163, 74, 153, 22);
			contentPanel.add(combobOdabirKupca);
			
			List<Kupac> kupci = kc.listaKupaca();
			
			for (Kupac k : kupci)
				combobOdabirKupca.addItem(k);
			
			combobOdabirKupca.setSelectedItem(null);
			
		}
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton btnObrisi = new JButton("Obriši");
				btnObrisi.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						
						Kupac k = (Kupac) combobOdabirKupca.getSelectedItem();
						
						if (k == null)
							JOptionPane.showMessageDialog(btnObrisi, "Morate odabrati kupca", "Greška", JOptionPane.ERROR_MESSAGE);
						else if (kc.obrisiKupca(k))
							JOptionPane.showMessageDialog(btnObrisi, "Uspešno obrisan kupac!", "Uspešno", JOptionPane.INFORMATION_MESSAGE);
						else
							JOptionPane.showMessageDialog(btnObrisi, "Došlo je do greške!", "Greška", JOptionPane.ERROR_MESSAGE);
					}
				});
				btnObrisi.setActionCommand("OK");
				buttonPane.add(btnObrisi);
				getRootPane().setDefaultButton(btnObrisi);
			}
		}
	}

}
