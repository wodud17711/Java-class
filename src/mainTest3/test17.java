package mainTest3;

import java.util.HashSet;
import java.util.Objects;

class Employee{
	String name;
	int no;
	
	Employee(String name, int no){
		this.name = name;
		this.no = no;
	}
	
	@Override
	public boolean equals(Object o) {
		if(o instanceof Employee) {
			Employee tmp = (Employee)o;
			return this.name == tmp.name && this.no == tmp.no;
		}else {
			return false;
		}
		
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(name, no);
	}
}

public class test17 {

	public static void main(String[] args) {
		HashSet<Employee> employee = new HashSet<>();
		employee.add(new Employee("Yujin",101));
		employee.add(new Employee("Hyejin",102));
		employee.add(new Employee("Yujin",101));
		
		System.out.println("등록된 사원 목록:");
		for(Employee e : employee) {
			System.out.println("- " + e.name + " (사번: " + e.no + ")");
		}

	}

}
