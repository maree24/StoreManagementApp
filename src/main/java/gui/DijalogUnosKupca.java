package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.JobAttributes;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import crud.KupacCrud;
import model.Kupac;

public class DijalogUnosKupca extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTextField txtIme;
	private JTextField txtPrezime;
	
	private KupacCrud kc = new KupacCrud();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			DijalogUnosKupca dialog = new DijalogUnosKupca();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public DijalogUnosKupca() {
		setResizable(false);
		setModal(true);
		setTitle("Unos Kupca");
		setBackground(new Color(0, 0, 0));
		setBounds(100, 100, 462, 255);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(new Color(244, 253, 255));
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel lblUnosKupca = new JLabel("Unos novog kupca");
			lblUnosKupca.setFont(new Font("Stencil", Font.PLAIN, 20));
			lblUnosKupca.setBounds(10, 11, 244, 26);
			contentPanel.add(lblUnosKupca);
		}
		{
			JLabel lblIme = new JLabel("Unesite ime kupca:");
			lblIme.setFont(new Font("Gadugi", Font.PLAIN, 17));
			lblIme.setBounds(10, 70, 161, 26);
			contentPanel.add(lblIme);
		}
		{
			JLabel lblPrezime = new JLabel("Unesite prezime kupca:");
			lblPrezime.setFont(new Font("Gadugi", Font.PLAIN, 17));
			lblPrezime.setBounds(10, 118, 214, 26);
			contentPanel.add(lblPrezime);
		}
		
		txtIme = new JTextField();
		txtIme.setBounds(217, 70, 201, 26);
		contentPanel.add(txtIme);
		txtIme.setColumns(10);
		
		txtPrezime = new JTextField();
		txtPrezime.setColumns(10);
		txtPrezime.setBounds(217, 124, 201, 26);
		contentPanel.add(txtPrezime);
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setBackground(new Color(255, 255, 255));
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton btnUnesi = new JButton("Unesi");
				btnUnesi.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						
						String ime = txtIme.getText();
						String prezime = txtPrezime.getText();
						
						Kupac k = new Kupac(ime, prezime);
						
						if (ime.length() == 0 || prezime.length() == 0)
							JOptionPane.showMessageDialog(btnUnesi, "Morate uneti i ime i prezime", "Greška", JOptionPane.ERROR_MESSAGE);
						else if (kc.insertKupac(k))
							JOptionPane.showMessageDialog(btnUnesi, "Uspešno dodat novi kupac!", "Uspešno", JOptionPane.INFORMATION_MESSAGE);
						else
							JOptionPane.showInternalMessageDialog(btnUnesi, "Došlo je do greške", "Greška", JOptionPane.ERROR_MESSAGE);
						
						txtIme.setText("");
						txtPrezime.setText("");
						
					}
				});
				btnUnesi.setFont(new Font("Tahoma", Font.PLAIN, 11));
				btnUnesi.setActionCommand("OK");
				buttonPane.add(btnUnesi);
				getRootPane().setDefaultButton(btnUnesi);
			}
		}
	}
}
