package gui;

import java.awt.BorderLayout;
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
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;

import crud.KupacCrud;
import model.Kupac;

public class DijalogPrikazArtikala extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTable table;
	
	private KupacCrud kc = new KupacCrud();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			DijalogPrikazArtikala dialog = new DijalogPrikazArtikala();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public DijalogPrikazArtikala() {
		setBounds(100, 100, 729, 419);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(new BorderLayout(0, 0));
		{
			JPanel panel = new JPanel();
			contentPanel.add(panel, BorderLayout.NORTH);
			panel.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
			{
				JLabel lblIzbogKupca = new JLabel("Izaberite kupca:");
				lblIzbogKupca.setFont(new Font("Gadugi", Font.PLAIN, 16));
				panel.add(lblIzbogKupca);
			}
			
			JComboBox<Kupac> combobOdabirKupca;
			
			{
				combobOdabirKupca = new JComboBox<Kupac>();
				panel.add(combobOdabirKupca);
				
				List<Kupac> kupci = kc.listaKupaca();
				
				for (Kupac k : kupci)
					combobOdabirKupca.addItem(k);
			}
			{
				JButton btnPrikazi = new JButton("Prikaži");
				btnPrikazi.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						
						Kupac k = (Kupac) combobOdabirKupca.getSelectedItem();
						
						TableModelArtikli tma = new TableModelArtikli(kc.sviArtikliKupca(k));
						table.setModel(tma);
					}
				});
				panel.add(btnPrikazi);
			}
		}
		{
			JScrollPane scrollPane = new JScrollPane();
			contentPanel.add(scrollPane, BorderLayout.CENTER);
			{
				table = new JTable();
				scrollPane.setViewportView(table);
			}
		}
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
		}
	}

}
