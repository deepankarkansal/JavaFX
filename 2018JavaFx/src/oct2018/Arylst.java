package oct2018;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;

class Employee
{
	String name;
	Employee(String n)
	{
		name=n;
	}
}
public class Arylst 
{
	public static void main(String[] args) 
	{
		ArrayList<Employee> staff=new ArrayList<Employee>();
		staff.add(new Employee("Aman"));
		staff.add(new Employee("Harry Potter"));
		staff.add(new Employee("Hermoini"));
		staff.add(new Employee("Ron"));
	for (int i = 0; i < staff.size(); i++) 
		{
			System.out.println(staff.get(i).name);//staff.get(i)==staff[i]
			
		}
		
		for (Employee employee : staff) 
		{
			System.out.println(employee.name);
			
		}
		
		Iterator<Employee> itr=staff.iterator();
		while(itr.hasNext())
		{
			Employee emp=itr.next();
			System.out.println(emp.name);
		}
		
		Enumeration<Employee> enm=Collections.enumeration(staff);
		while(enm.hasMoreElements())
		{
			Employee emp=enm.nextElement();
			System.out.println(emp.name);
		}
		

	}

}
