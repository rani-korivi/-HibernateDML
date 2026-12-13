package com.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
   private static SessionFactory sessionFactory=null;
   public static SessionFactory getSessionFactory() {
	   if(sessionFactory == null) {
		   Configuration cfg=new Configuration();
		   cfg.configure("hibernate.cfg.xml");
		   sessionFactory=cfg.buildSessionFactory();
		   return sessionFactory;
	   }else {
		   return sessionFactory;
	   }
	   
   }
}
