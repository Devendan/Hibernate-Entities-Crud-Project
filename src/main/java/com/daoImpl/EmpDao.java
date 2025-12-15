package com.daoImpl;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.Entity.Employee;
import com.empUtil.Sessionfactory;

public class EmpDao {
	
	public void saveEmp(Employee emp) {
		Transaction tx=null;
		try(Session session=Sessionfactory.getSessionFactory().openSession()){
			tx=session.beginTransaction();
			session.persist(emp);
			tx.commit();
		}catch(Exception e) {
			if(tx!=null) {
				tx.rollback();
			}
			e.printStackTrace();
		}
	}
	
	public Employee getEmployee(int id) {
		try(Session session =Sessionfactory.getSessionFactory().openSession()){
			return session.get(Employee.class,id);
		}
	}
	
	public void updateEmp(Employee emp) {
		Transaction tx=null;
		try(Session session=Sessionfactory.getSessionFactory().openSession()){
			tx=session.beginTransaction();
			
			Employee exEmp=session.get(Employee.class,emp.getEmpId());
			if(exEmp!=null) {
				exEmp.setEmpName(emp.getEmpName());
				session.merge(exEmp);
			}
			tx.commit();
		}catch(Exception e) {
			if(tx!=null) {
				tx.rollback();
			}
			e.printStackTrace();
		}
	}
	
	public void deleteEmp(int id) {
		Transaction tx=null;
		try(Session session=Sessionfactory.getSessionFactory().openSession()){
			tx=session.beginTransaction();
			Employee Emp=session.get(Employee.class,id);
			
			if(Emp!=null) {
			  session.remove(Emp);
			}
			tx.commit();
		}
	}

}
