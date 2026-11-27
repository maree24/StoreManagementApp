package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;


/**
 * The persistent class for the MM7523_KATEGORIJA database table.
 * 
 */
@Entity
@Table(name="MM7523_KATEGORIJA")
@NamedQuery(name="Kategorija.findAll", query="SELECT k FROM Kategorija k")
public class Kategorija implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@SequenceGenerator(name="MM7523_KATEGORIJA_IDKAT_GENERATOR", sequenceName="MM7523_KATEGORIJA_PK")
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="MM7523_KATEGORIJA_IDKAT_GENERATOR")
	private int idkat;

	private String naziv;

	//bi-directional many-to-one association to Artikal
	@OneToMany(mappedBy="kategorija")
	private List<Artikal> artikli;

	public Kategorija() {
		this.artikli = new ArrayList<Artikal>();
	}
	
	public Kategorija(String naziv) {
		this();
		this.naziv = naziv;
	}


	public int getIdkat() {
		return this.idkat;
	}

	public void setIdkat(int idkat) {
		this.idkat = idkat;
	}

	public String getNaziv() {
		return this.naziv;
	}

	public void setNaziv(String naziv) {
		this.naziv = naziv;
	}

	public List<Artikal> getArtikli() {
		return this.artikli;
	}

	public void setArtikli(List<Artikal> artikli) {
		this.artikli = artikli;
	}

	public Artikal addArtikli(Artikal artikli) {
		getArtikli().add(artikli);
		artikli.setKategorija(this);

		return artikli;
	}

	public Artikal removeArtikli(Artikal artikli) {
		getArtikli().remove(artikli);
		artikli.setKategorija(null);

		return artikli;
	}
	
	@Override
	public String toString() {
		
		return "Kat: " + naziv;
	}

}