package OOPPart4;

//subclass for Employee1

public class Manager extends Employee1 {
	String department;
	
	
	Manager(String name,int salary,String department){
		super(name,salary);
		this.department=department;
	}
	
	public static void main(String[] args){
		Manager details=new Manager("Alpha",30000,"Education");
		System.out.println("Name: "+details.name);
		System.out.println("Salary: "+details.salary);
		System.out.println("Department: "+details.department);
		
	}

}
