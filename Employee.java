package oops;

public class Employee {

	private int id,salary;
	private String firstName;
	private String lastName;

	public Employee(int id, String firstName, String lastName, int salary) {
		
		this.id=id;
		this.firstName=firstName;
		this.lastName=lastName;
		this.salary=salary;
	}
	
	public int getId() {
		return id;
		
	}
	
	public String getFirstName() {
		return firstName;
		
	}
	
	public String getLastName() {
		return lastName;
		
	}
	
	public String getName() {
		return firstName + " " + lastName;
		
	}
	
	public int getSalary() {
		return salary;
			
	}
	
	public void setSalary(int salary) {
		this.salary=salary;
	}
	
	public int getAnnualSalary(){
		return salary * 12;
	}
	
	public int raiseSalary(int percent) {
		double raiseAmount=salary*(percent/100.0);
		this.salary += raiseAmount;
		return salary;
		
	}
	
	@Override
	public String toString() {
		return "Employee[id=" + id +",name=" +getName() + ", salary=" + salary + "]";
	}
	
	public static void main(String[] args) {
		
		
		Employee e = new Employee(01,"Ram","Kumar",20000);
		System.out.println(e);
		System.out.println("Annual Salary: "+ e.getAnnualSalary());
		e.raiseSalary(10);
		System.out.println("After Salary change:");
		System.out.println(e);
		
	}

}
