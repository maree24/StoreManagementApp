package crud;

import java.util.List;
import java.util.stream.Collectors;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;

import model.Artikal;
import model.Kupac;
import model.NaRacunu;
import utils.PersistenceUtil;

public class KupacCrud {
	
	public boolean insertKupac(Kupac k) {
		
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
	
	public Kupac findKupac(int idK) {
		
		EntityManager em = PersistenceUtil.getEntityManager();
		Kupac k = em.find(Kupac.class, idK);
		em.close();
		
		return k;
	}
	
	public boolean obrisiKupca(Kupac k) {
		
		EntityManager em = PersistenceUtil.getEntityManager();
		EntityTransaction et = null;
		
		boolean obrisan = false;
		
		try {
			
			et = em.getTransaction();
			et.begin();
			
			k = em.merge(k);
			em.remove(k);
			
			em.flush();
			et.commit();
			
			obrisan = true;
			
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
		
		return obrisan;
	}
	
	public List<Kupac> listaKupaca() {
		
		EntityManager em = PersistenceUtil.getEntityManager();
		String upit = "select k from Kupac k order by k.prezime";
		Query q = em.createQuery(upit);
		List<Kupac> kupci = q.getResultList();
		em.close();
		
		return kupci;
	}
	
	public List<NaRacunu> sviArtikliKupca(Kupac k) {
		
		EntityManager em = PersistenceUtil.getEntityManager();
		
		k = em.merge(k);
		k.getRacuniK().size();
		
		List<NaRacunu> artikli = k.getRacuniK().stream()
				.flatMap(r -> r.getStavkeSaRacuna().stream())
				.collect(Collectors.toList());
		
		em.close();
		
		return artikli;
	}
}
