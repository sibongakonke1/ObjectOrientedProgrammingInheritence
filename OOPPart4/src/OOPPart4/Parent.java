package OOPPart4;
//The exercises in this package demonstrate my understanding of inheritance in Object Oriented Programming
//Superclass for Employee

// In this exercise Class Child inherits parent, details of parents and child gets printed

public class Parent {
	String name;
	int age;
	
	
	public Parent(String name,int age) {
		this.name=name;
		this.age=age;
	}
	
	
	
	public static void main(String[] args){
		Parent details=new Parent("Angelina",50);
		System.out.println(details.name);
		System.out.println(details.age);
	}
}

class Child extends Parent{
	String course;

	Child (String name,int age, String course){
		super(name,age);
		this.course=course;
	}
	
	public static void main(String[] args) {
	Child myChild=new Child("Sarah",21,"Computer Science");
	System.out.println("Name: "+ myChild.name);
	System.out.println("Age: "+myChild.age);
	System.out.println("Course: "+myChild.course);
		
	
	
	}
}