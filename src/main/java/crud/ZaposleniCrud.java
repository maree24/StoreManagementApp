package crud;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;

import model.Zaposleni;
import utils.PersistenceUtil;

public class ZaposleniCrud {
	
	public boolean insertZaposleni(Zaposleni z) {
		
		EntityManager em = PersistenceUtil.getEntityManager();
		EntityTransaction et = null;
		
		boolean uneto = false;
		
		try {
			
			et = em.getTransaction();
			et.begin();
			
			em.persist(z);
			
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
	
	public Zaposleni findZaposleni(int idZ) {
		
		EntityManager em = PersistenceUtil.getEntityManager();
		Zaposleni z = em.find(Zaposleni.class, idZ);
		em.close();
		
		return z;
	}
	
	public List<Zaposleni> listaZaposlenih() {
		
		EntityManager em = PersistenceUtil.getEntityManager();
		String upit = "select z from Zaposleni z order by z.prezime";
		Query q = em.createQuery(upit);
		List<Zaposleni> zaposleni = q.getResultList();
		em.close();
		
		return zaposleni;
	}
}
