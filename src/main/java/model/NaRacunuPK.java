package model;

import java.io.Serializable;
import javax.persistence.*;

/**
 * The primary key class for the MM7523_NA_RACUNU database table.
 * 
 */
@Embeddable
public class NaRacunuPK implements Serializable {
	//default serial version id, required for serializable classes.
	private static final long serialVersionUID = 1L;

	@Column(name="ARTIKAL_IDA", insertable=false, updatable=false)
	private int artikalIda;

	@Column(name="RACUN_IDR", insertable=false, updatable=false)
	private int racunIdr;

	public NaRacunuPK() {
	}
	
	
	public NaRacunuPK(int artikalIda, int racunIdr) {
		this.artikalIda = artikalIda;
		this.racunIdr = racunIdr;
	}


	public long getArtikalIda() {
		return this.artikalIda;
	}
	public void setArtikalIda(int artikalIda) {
		this.artikalIda = artikalIda;
	}
	public long getRacunIdr() {
		return this.racunIdr;
	}
	public void setRacunIdr(int racunIdr) {
		this.racunIdr = racunIdr;
	}

	public boolean equals(Object other) {
		if (this == other) {
			return true;
		}
		if (!(other instanceof NaRacunuPK)) {
			return false;
		}
		NaRacunuPK castOther = (NaRacunuPK)other;
		return 
			(this.artikalIda == castOther.artikalIda)
			&& (this.racunIdr == castOther.racunIdr);
	}

	public int hashCode() {
		final int prime = 31;
		int hash = 17;
		hash = hash * prime + ((int) (this.artikalIda ^ (this.artikalIda >>> 32)));
		hash = hash * prime + ((int) (this.racunIdr ^ (this.racunIdr >>> 32)));
		
		return hash;
	}
}