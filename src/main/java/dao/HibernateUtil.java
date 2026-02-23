package dao;


import org.hibernate.HibernateException;
import org.hibernate.cfg.Configuration;
import org.hibernate.*;

public class HibernateUtil {
	public static SessionFactory sessionFactory;
	public static SessionFactory getSessionFactory() {
		if(sessionFactory==null) {
			try {
				
				 Configuration config=new Configuration();
				 sessionFactory = config.configure("dao/hibernate.cfg.xml").buildSessionFactory();
				
			}
			catch(HibernateException e) {
				e.printStackTrace();
				sessionFactory=null;
			}
		}
		return sessionFactory;
	}
	
	public static void main(String[] argv) {
		HibernateUtil.getSessionFactory();
	}
	
	

}
