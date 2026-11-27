package model;

import java.io.Serializable;
import javax.persistence.*;


/**
 * The persistent class for the MM7523_ARTIKAL database table.
 * 
 */
@Entity
@Table(name="MM7523_ARTIKAL")
@NamedQuery(name="Artikal.findAll", query="SELECT a FROM Artikal a")
public class Artikal implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@SequenceGenerator(name="MM7523_ARTIKAL_IDA_GENERATOR", sequenceName="MM7523_ARTIKAL_PK")
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="MM7523_ARTIKAL_IDA_GENERATOR")
	private int ida;

	private double cena;

	private String naziv;

	//bi-directional many-to-one association to Kategorija
	@ManyToOne
	private Kategorija kategorija;

	public Artikal() {
	}
	
	public Artikal(double cena, String naziv, Kategorija kategorija) {
		this.cena = cena;
		this.naziv = naziv;
		this.kategorija = kategorija;
	}


	public int getIda() {
		return this.ida;
	}

	public void setIda(int ida) {
		this.ida = ida;
	}

	public double getCena() {
		return this.cena;
	}

	public void setCena(double cena) {
		this.cena = cena;
	}

	public String getNaziv() {
		return this.naziv;
	}

	public void setNaziv(String naziv) {
		this.naziv = naziv;
	}

	public Kategorija getKategorija() {
		return this.kategorija;
	}

	public void setKategorija(Kategorija kategorija) {
		this.kategorija = kategorija;
	}
	
	@Override
	public String toString() {
		
		return "'A': " + ida + ", " + naziv + ", " + cena;
	}

}