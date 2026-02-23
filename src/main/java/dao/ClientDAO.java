package dao;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;

import bo.Client;
import org.hibernate.Transaction;

public class ClientDAO {
		
	public void create(Client client) {
		Transaction tx=null;
			try {
			Session session=HibernateUtil.getSessionFactory().openSession();
			tx=session.beginTransaction();//démarre la transaction
			session.persist(client);
			tx.commit();
			session.close();
		}
		catch(HibernateException e) {
			tx.rollback();
			e.printStackTrace();
		}
	}
	
	public void update(Client client) {
		Transaction tx=null;
			try {
			Session session=HibernateUtil.getSessionFactory().openSession();
			tx=session.beginTransaction();
			session.saveOrUpdate(client);
			tx.commit();
			session.close();
		}
		catch(HibernateException e) {
			tx.rollback();
			e.printStackTrace();
		}
	}
	public boolean delete(Client client) {
		Transaction tx=null;
			try {
			Session session=HibernateUtil.getSessionFactory().openSession();
			tx=session.beginTransaction();
			session.remove(client);
			tx.commit();
			session.close();
			return true;
		}
		catch(HibernateException e) {
			tx.rollback();
			return false;
		}
	}
	public Client findById(int id) {
			Transaction tx=null;
			Client C=null;
				try {
				Session session=HibernateUtil.getSessionFactory().openSession();
				tx=session.beginTransaction();
				C=session.find(Client.class, id);
				tx.commit();
				session.close();
				return C;
			}
			catch(HibernateException e) {
				tx.rollback();
				e.printStackTrace();
				return C;
			
			}
	}
	
	
	public List<Client> findByName(String nom) {
		Transaction tx=null;
		List<Client> clients = null;
			try {
			Session session=HibernateUtil.getSessionFactory().openSession();
			tx=session.beginTransaction();
			clients = session.createQuery("from Client WHERE lower(nom) LIKE lower(:nom)", Client.class)
					.setParameter("nom", "%"+nom+"%").list();
			tx.commit();
			session.close();
			return clients;
		}
		catch(HibernateException e) {
			tx.rollback();
			e.printStackTrace();
			return clients;
		
		}
	}
	
	public List<Client> findAll() {
	    Session session = HibernateUtil.getSessionFactory().openSession();
	    List<Client> clients = null;
	    try {
	        //recuperer tous les clients
	        clients = session.createQuery("from Client", Client.class).list();
	    } catch (HibernateException e) {
	        e.printStackTrace();
	    } finally {
	        session.close();
	    }
	    return clients;
	}
	
		public static void main(String[] args) {
			System.out.println(new ClientDAO().findById(1));
		}
}
