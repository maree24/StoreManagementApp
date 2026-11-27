package crud;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import model.Kategorija;
import utils.PersistenceUtil;

public class KategorijaCrud {
	
	public boolean insertKategorija(Kategorija k) {
		
		EntityManager em = PersistenceUtil.getEntityManager();
		EntityTransaction et = null;
		
		boolean uneto = false;
		
		try {
			
			et = em.getTransaction();
			et.begin();
			
			em.persist(k);
			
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
	
	public Kategorija findKategorija(int idKat) {
		
		EntityManager em = PersistenceUtil.getEntityManager();
		Kategorija k = em.find(Kategorija.class, idKat);
		em.close();
		
		return k;
	}
}
