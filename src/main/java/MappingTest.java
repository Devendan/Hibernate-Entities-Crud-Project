import java.util.ArrayList;
import java.util.List;

import com.Entity.Department;
import com.Entity.Employee;
import com.daoImpl.DeptDao;
import com.daoImpl.EmpDao;

public class MappingTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		EmpDao eDao=new EmpDao();
		DeptDao dDao=new DeptDao();
		Employee e1=new Employee();
		Employee e2=new Employee();
		Department dept=new Department();
		
		dept.setName("Pharmacy");
		e1.setEmpName("Alina");
		e2.setEmpName("Bab");
		e1.setDepart(dept);
		e2.setDepart(dept);
		List<Employee> emps=new ArrayList<>();
		emps.add(e2);
		emps.add(e1);
		
		dept.setEmployee(emps);
		
		dDao.saveDept(dept);

	}

}
