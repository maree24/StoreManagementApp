package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;


/**
 * The persistent class for the MM7523_KUPAC database table.
 * 
 */
@Entity
@Table(name="MM7523_KUPAC")
@NamedQuery(name="Kupac.findAll", query="SELECT k FROM Kupac k")
public class Kupac implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@SequenceGenerator(name="MM7523_KUPAC_IDK_GENERATOR", sequenceName="MM7523_KUPAC_PK")
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="MM7523_KUPAC_IDK_GENERATOR")
	private int idk;

	private String ime;

	private String prezime;

	//bi-directional many-to-one association to Racun
	@OneToMany(mappedBy="kupac", cascade = CascadeType.REMOVE)
	private List<Racun> racuniK;

	public Kupac() {
		this.racuniK = new ArrayList<Racun>();
	}
	

	public Kupac(String ime, String prezime) {
		this();
		this.ime = ime;
		this.prezime = prezime;
	}



	public int getIdk() {
		return this.idk;
	}

	public void setIdk(int idk) {
		this.idk = idk;
	}

	public String getIme() {
		return this.ime;
	}

	public void setIme(String ime) {
		this.ime = ime;
	}

	public String getPrezime() {
		return this.prezime;
	}

	public void setPrezime(String prezime) {
		this.prezime = prezime;
	}

	public List<Racun> getRacuniK() {
		return this.racuniK;
	}

	public void setRacuniK(List<Racun> racuniK) {
		this.racuniK = racuniK;
	}

	public Racun addRacuniK(Racun racuniK) {
		getRacuniK().add(racuniK);
		racuniK.setKupac(this);

		return racuniK;
	}

	public Racun removeRacuniK(Racun racuniK) {
		getRacuniK().remove(racuniK);
		racuniK.setKupac(null);

		return racuniK;
	}
	
	@Override
	public String toString() {
		
		return "'K': " + idk + ", "  + ime + " " + prezime;
	}

}