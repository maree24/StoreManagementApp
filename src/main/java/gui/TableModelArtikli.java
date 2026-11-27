package gui;

import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

import javax.swing.table.AbstractTableModel;

import model.Artikal;
import model.NaRacunu;

public class TableModelArtikli extends AbstractTableModel{

	private List<Artikal> stavkeSvihRacuna;
	
	//ovu mapu sam koristio jer kada zelim da prikazem artikle koje je kupio neki kupac moram uzeti
	// cenu iz klase NaRacunu jer je to cena za koju je kupac kupio proizvod. Ako bi uzeo samo cenu
	// sa artikla to ne bi bilo dobro jer se cena sa racuna moze razlikovati od trenutne
	private HashMap<Artikal, Double> mapa;
	
	public TableModelArtikli(List<NaRacunu> artikli) {
		this.mapa = new HashMap<Artikal, Double>();
		
		
		for (NaRacunu nr : artikli) {
			this.mapa.put(nr.getArtikal(), nr.getCena());
		}
		
		this.stavkeSvihRacuna = this.mapa.entrySet().stream()
				.map(e -> e.getKey())
				.sorted((a1, a2) -> a1.getIda() - a2.getIda())
				.collect(Collectors.toList());
		
	}
	
	@Override
	public int getRowCount() {
		
		return this.stavkeSvihRacuna.size();
	}

	@Override
	public int getColumnCount() {
		return 3;
	}

	@Override
	public Object getValueAt(int rowIndex, int columnIndex) {
		
		Artikal a = stavkeSvihRacuna.get(rowIndex);
		
		switch(columnIndex) {
		case 0: return a.getIda();
		case 1: return a.getNaziv();
		case 2: return mapa.get(a);
		}
		
		return null;
	}
	
	public String getColumnName(int i) {
		
		switch(i) {
		case 0: return "ID Artikla";
		case 1: return "Naziv Artikla";
		case 2: return "Cena Artikla";
		}
		
		return null;
	}
}
