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
 * The persistent class for the MM7523_ZAPOSLENI database table.
 * 
 */
@Entity
@Table(name="MM7523_ZAPOSLENI")
@NamedQuery(name="Zaposleni.findAll", query="SELECT z FROM Zaposleni z")
public class Zaposleni implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@SequenceGenerator(name="MM7523_ZAPOSLENI_IDZ_GENERATOR", sequenceName="MM7523_ZAPOSLENI_PK")
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="MM7523_ZAPOSLENI_IDZ_GENERATOR")
	private int idz;

	private String ime;

	private String prezime;

	//bi-directional many-to-one association to Racun
	@OneToMany(mappedBy="zaposleni")
	private List<Racun> racuniZ;

	public Zaposleni() {
		this.racuniZ = new ArrayList<Racun>();
	}
	
	
	public Zaposleni(String ime, String prezime) {
		this();
		this.ime = ime;
		this.prezime = prezime;
	}

	public int getIdz() {
		return this.idz;
	}

	public void setIdz(int idz) {
		this.idz = idz;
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

	public List<Racun> getRacuniZ() {
		return this.racuniZ;
	}

	public void setRacuniZ(List<Racun> racuniZ) {
		this.racuniZ = racuniZ;
	}

	public Racun addRacuniZ(Racun racuniZ) {
		getRacuniZ().add(racuniZ);
		racuniZ.setZaposleni(this);

		return racuniZ;
	}

	public Racun removeRacuniZ(Racun racuniZ) {
		getRacuniZ().remove(racuniZ);
		racuniZ.setZaposleni(null);

		return racuniZ;
	}
	
	@Override
	public String toString() {
		
		return "'Z': " + idz + ", " + ime + " " + prezime;
	}

}