package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import oracle.net.aso.s;


/**
 * The persistent class for the MM7523_RACUN database table.
 * 
 */
@Entity
@Table(name="MM7523_RACUN")
@NamedQuery(name="Racun.findAll", query="SELECT r FROM Racun r")
public class Racun implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@SequenceGenerator(name="MM7523_RACUN_IDR_GENERATOR", sequenceName="MM7523_RACUN_PK")
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="MM7523_RACUN_IDR_GENERATOR")
	private int idr;

	@Temporal(TemporalType.DATE)
	private Date datum;

	private double ukupnacena;

	//bi-directional many-to-one association to NaRacunu
	@OneToMany(mappedBy="racun", cascade = CascadeType.REMOVE)
	private List<NaRacunu> stavkeSaRacuna;

	//bi-directional many-to-one association to Kupac
	@ManyToOne
	private Kupac kupac;

	//bi-directional many-to-one association to Zaposleni
	@ManyToOne
	private Zaposleni zaposleni;

	public Racun() {
		this.stavkeSaRacuna = new ArrayList<NaRacunu>();
	}
	
	public Racun(Date datum, Kupac kupac, Zaposleni zaposleni) {
		this();
		this.datum = datum;
		this.ukupnacena = 0.0;
		this.kupac = kupac;
		this.zaposleni = zaposleni;
	}

	public int getIdr() {
		return this.idr;
	}

	public void setIdr(int idr) {
		this.idr = idr;
	}

	public Date getDatum() {
		return this.datum;
	}

	public void setDatum(Date datum) {
		this.datum = datum;
	}

	public double getUkupnacena() {
		return this.ukupnacena;
	}

	public void setUkupnacena(double ukupnacena) {
		this.ukupnacena = ukupnacena;
	}

	public List<NaRacunu> getStavkeSaRacuna() {
		return this.stavkeSaRacuna;
	}

	public void setStavkeSaRacuna(List<NaRacunu> stavkeSaRacuna) {
		this.stavkeSaRacuna = stavkeSaRacuna;
	}

	public NaRacunu addStavkeSaRacuna(NaRacunu stavkeSaRacuna) {
		getStavkeSaRacuna().add(stavkeSaRacuna);
		stavkeSaRacuna.setRacun(this);

		return stavkeSaRacuna;
	}

	public NaRacunu removeStavkeSaRacuna(NaRacunu stavkeSaRacuna) {
		getStavkeSaRacuna().remove(stavkeSaRacuna);
		stavkeSaRacuna.setRacun(null);

		return stavkeSaRacuna;
	}

	public Kupac getKupac() {
		return this.kupac;
	}

	public void setKupac(Kupac kupac) {
		this.kupac = kupac;
	}

	public Zaposleni getZaposleni() {
		return this.zaposleni;
	}

	public void setZaposleni(Zaposleni zaposleni) {
		this.zaposleni = zaposleni;
	}
	
	@Override
	public String toString() {
		
		StringBuilder sb = new StringBuilder();
		
		sb.append("Racun " + idr + ", Ukupno: " + ukupnacena + "\n");
		
		for (NaRacunu nr : stavkeSaRacuna) {
			
			sb.append(nr + "\n");
		}
		
		return sb.toString();
	}

}