package OOPPart4;

//Subclass of class parent

public class Employee extends Parent {
	int salary;
	
	
	Employee(String name,int age,int salary){
		super(name,age);
		this.salary=salary;
	}
	
	public static void main(String[] args) {
		Employee details= new Employee("John",30,25000);
		System.out.println("Name: "+details.name);
		System.out.println("Age: "+details.age);
		System.out.println("Salary "+details.salary);
		
	}

}
