package com.empUtil;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Sessionfactory {
	
	private static SessionFactory sessionFactory;
	static {
		try {
			sessionFactory=new Configuration().configure().buildSessionFactory();
			System.out.println("Session Factory is created Sucessfully");
			
		}catch(Exception e) {
			System.out.println("Cannot created the sessionFactory");
			e.printStackTrace();
		}
	}
	
	public static SessionFactory getSessionFactory() {
		return sessionFactory;
	}
}
