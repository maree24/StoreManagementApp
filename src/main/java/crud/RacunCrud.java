package crud;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import model.Artikal;
import model.NaRacunu;
import model.Racun;
import utils.PersistenceUtil;

public class RacunCrud {
	
	public boolean insertRacun(Racun r) {
		
		EntityManager em = PersistenceUtil.getEntityManager();
		EntityTransaction et = null;
		
		boolean uneto = false;
		
		try {
			
			et = em.getTransaction();
			et.begin();
			
			em.persist(r);
			
			em.flush();
			et.commit();
			
			uneto = true;
			
		}
		catch (Exception e) {
			
			e.printStackTrace();
			
			if (et != null) {
				et.rollback();
			}
		}
		finally {
			
			if (em != null || em.isOpen())
				em.close();
		}
		
		return uneto;
	}
	
	public Racun findRacun(int idR) {
		
		EntityManager em = PersistenceUtil.getEntityManager();
		Racun r = em.find(Racun.class, idR);
		em.close();
		
		return r;
	}
	
	public void izracunajTotal(Racun r) {
		
		EntityManager em = PersistenceUtil.getEntityManager();
		EntityTransaction et = null;
		
		try {
			
			et = em.getTransaction();
			et.begin();
			
			r = em.find(Racun.class, r.getIdr());
			double total = 0.0;
			
			List<NaRacunu> stavke = r.getStavkeSaRacuna();
			
			for (NaRacunu nr : stavke) {
				
				total += nr.getCena() * nr.getKolicina();
			}
			
			r.setUkupnacena(total);
			em.merge(r);
			
			em.flush();
			et.commit();	
		}
		catch (Exception e) {
			
			e.printStackTrace();
			
			if (et != null) {
				et.rollback();
			}
		}
		finally {
			
			if (em != null || em.isOpen())
				em.close();
		}
	}
	
	public boolean insertStavka(double kolicina, Artikal a, Racun r) {
		
		EntityManager em = PersistenceUtil.getEntityManager();
		EntityTransaction et = null;
		
		boolean uneto = false;
		
		try {
			
			et = em.getTransaction();
			et.begin();
			
			a = em.merge(a);
			r = em.merge(r);
			
			NaRacunu nr = new NaRacunu(a.getCena(), kolicina, a, r);
			
			em.persist(nr);
			
			em.flush();
			et.commit();
			
			uneto = true;
			
		}
		catch (Exception e) {
			
			e.printStackTrace();
			
			if (et != null) {
				et.rollback();
			}
		}
		finally {
			
			if (em != null || em.isOpen())
				em.close();
		}
		
		return uneto;
	}
}
