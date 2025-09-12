package JavaPrograms;

public class Employee {

	String empName;
	int empId;
	String position;
	
	
	public Employee(String empName ,int empId ,String position)
	{
		this.empName=empName;
		this.empId=empId;
		this.position=position;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	Employee emp=new Employee("aarati", 03, "Test Engineer");
		System.out.println(emp.empId);
		System.out.println(emp.empName);
		System.out.println(emp.position);
	}

}
