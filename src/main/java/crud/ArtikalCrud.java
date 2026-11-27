package crud;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;

import model.Artikal;
import utils.PersistenceUtil;

public class ArtikalCrud {
	
	public boolean insertArtikal(Artikal a) {
		
		EntityManager em = PersistenceUtil.getEntityManager();
		EntityTransaction et = null;
		
		boolean uneto = false;
		
		try {
			
			et = em.getTransaction();
			et.begin();
			
			em.persist(a);
			a.getKategorija().getArtikli().add(a);
			
			em.merge(a.getKategorija());
			
			em.flush();
			et.commit();
			
			uneto = true;
			
		}
		catch (Exception e) {
			
			e.printStackTrace();
			
			if (et != null)
				et.rollback();
		}
		finally {
			
			if (em != null || em.isOpen())
				em.close();
		}
		
		return uneto;
	}
	
	public Artikal findArtikal(int idA) {
		EntityManager em = PersistenceUtil.getEntityManager();
		Artikal a = em.find(Artikal.class, idA);
		em.close();
		
		return a;
	}
	
	public List<Artikal> listaArtikala() {
		EntityManager em = PersistenceUtil.getEntityManager();
		String upit = "select a from Artikal a order by a.ida";
		Query q = em.createQuery(upit);
		List<Artikal> artikli = q.getResultList();
		em.close();
		
		return artikli;
	}
}
