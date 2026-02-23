package dao;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import bo.Commande;
import bo.Ligne_Commande;

public class CommandeDAO {
	public void create(Commande commande) {
		Transaction tx=null;
		try {
			Session session=HibernateUtil.getSessionFactory().openSession();
			tx=session.beginTransaction();
			session.persist(commande);
			for(Ligne_Commande l:commande.getLignes()) {
				l.setCommande(commande);
				session.saveOrUpdate(l);	
			}
			tx.commit();
			session.close();
		}
		catch(HibernateException e) {
			tx.rollback();
			e.printStackTrace();
		}
	}
	public List<Commande> retreive() {
	    Session session = HibernateUtil.getSessionFactory().openSession();
	    List<Commande> liste = null;
	    try {
	        liste = session.createQuery("SELECT DISTINCT c FROM Commande c " +
                    "LEFT JOIN FETCH c.client " +
                    "LEFT JOIN FETCH c.lignes l " +
                    "LEFT JOIN FETCH l.produit", Commande.class).getResultList(); //pour tout recuperer sans planter
	    } catch (Exception e) {
	        e.printStackTrace();
	    } finally {
	        session.close();
	    }
	    return liste;
	}
	
}
