package com;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.entity.Employee;
import com.entity.Students;
import com.util.HibernateUtil;

public class DMLOperations{
	public static void main(String[] args) {
		
		SessionFactory sessionFactory=HibernateUtil.getSessionFactory();
		//SessionFactory sessionFactory2=HibernateUtil.getSessionFactory();
		//System.out.println("Session factory");
		Session session=sessionFactory.openSession();
		Employee emp= new Employee("Rani",40000);
		session.beginTransaction();
		session.persist(emp);
		session.getTransaction().commit();
		//Delete
		session.beginTransaction();
		Students st=new Students(4," ",0);
		session.remove(st);
     	session.getTransaction().commit();
		
		//update
		//get
		Students st2=session.find(Students.class,2);
		System.out.println(st2);
		//Students st2=new Students();
		//st.setId(1);
		st2.setMarks(97);
		System.out.println(st2);
		session.beginTransaction();
		session.merge(st2);
		session.getTransaction().commit();
		
		//DQL - select
		//select * from students where id=1
		Students st1=session.find(Students.class, 1);
		System.out.println(st1);
	}
	 private static void insert(Session session) {
	 Students st1=new Students(4,"navya",85);
    session.beginTransaction();
	  session.persist(st1);
   	 session.getTransaction().commit();	
	}
	
}
