package com.daoImpl;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.Entity.Department;
import com.empUtil.Sessionfactory;

public class DeptDao {
	
	public void saveDept(Department dept) {
		Transaction tx=null;
		try(Session session=Sessionfactory.getSessionFactory().openSession()){
			tx=session.beginTransaction();
			session.persist(dept);
			tx.commit();
		}catch(Exception e) {
			if(tx!=null) {
				tx.rollback();
			}
			e.printStackTrace();
		}
	}
	
	public Department getDept(int id) {
		try(Session session=Sessionfactory.getSessionFactory().openSession()){
			return session.get(Department.class,id);
			
		}
	}
	
	public void updateDept(Department dept) {
		Transaction tx=null;
		try(Session session=Sessionfactory.getSessionFactory().openSession()){
		   tx=session.beginTransaction();
		   
		   Department exDept= session.get(Department.class,dept.getId());
		   if(exDept!=null) {
			  // exDept.setEmployee(dept.getEmployee());
			   exDept.setName(dept.getName());
			   session.merge(exDept);
		   }
		}catch(Exception e) {
			if(tx!=null) tx.rollback();
			e.printStackTrace();
		}
	}
	
	public void deleteDept(int id) {
		Transaction tx=null;
		try(Session session=Sessionfactory.getSessionFactory().openSession()){
			tx=session.beginTransaction();
			Department dept=session.get(Department.class,id);
			if(dept!=null) {
				session.remove(dept);
			}
			tx.commit();
		}
	}

}
