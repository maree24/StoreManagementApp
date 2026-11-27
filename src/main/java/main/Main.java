package main;

import java.util.ArrayList;
import java.util.List;

import crud.ArtikalCrud;
import crud.KategorijaCrud;
import crud.KupacCrud;
import crud.RacunCrud;
import crud.ZaposleniCrud;
import model.Artikal;
import model.Kupac;
import model.Racun;
import model.Zaposleni;

public class Main {

	public static void main(String[] args) {
		
		KategorijaCrud kgc = new KategorijaCrud();
		ArtikalCrud ac = new ArtikalCrud();
		ZaposleniCrud zc = new ZaposleniCrud();
		KupacCrud kc = new KupacCrud();
		RacunCrud rc = new RacunCrud();
		
		System.exit(0);
	}

}
