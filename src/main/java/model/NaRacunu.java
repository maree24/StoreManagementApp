package model;

import java.io.Serializable;
import javax.persistence.*;


/**
 * The persistent class for the MM7523_NA_RACUNU database table.
 * 
 */
@Entity
@Table(name="MM7523_NA_RACUNU")
@NamedQuery(name="NaRacunu.findAll", query="SELECT n FROM NaRacunu n")
public class NaRacunu implements Serializable {
	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private NaRacunuPK id;

	private double cena;

	private double kolicina;

	//uni-directional many-to-one association to Artikal
	@ManyToOne
	@MapsId("artikalIda")
	private Artikal artikal;

	//bi-directional many-to-one association to Racun
	@ManyToOne
	@MapsId("racunIdr")
	private Racun racun;

	public NaRacunu() {
	}
	
	public NaRacunu(double cena, double kolicina, Artikal artikal, Racun racun) {
		this.cena = cena;
		this.kolicina = kolicina;
		this.artikal = artikal;
		this.racun = racun;
		
		this.id = new NaRacunuPK(artikal.getIda(), racun.getIdr());
	}


	public NaRacunuPK getId() {
		return this.id;
	}

	public void setId(NaRacunuPK id) {
		this.id = id;
	}

	public double getCena() {
		return this.cena;
	}

	public void setCena(double cena) {
		this.cena = cena;
	}

	public double getKolicina() {
		return this.kolicina;
	}

	public void setKolicina(double kolicina) {
		this.kolicina = kolicina;
	}

	public Artikal getArtikal() {
		return this.artikal;
	}

	public void setArtikal(Artikal artikal) {
		this.artikal = artikal;
	}

	public Racun getRacun() {
		return this.racun;
	}

	public void setRacun(Racun racun) {
		this.racun = racun;
	}
	
	@Override
	public String toString() {
		
		return artikal  + ", 'K': " + kolicina;
	}

}