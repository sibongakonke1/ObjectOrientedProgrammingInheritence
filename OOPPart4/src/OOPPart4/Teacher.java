package OOPPart4;

//subclass for person

public class Teacher extends Person {
	String subject;
	
	
	 Teacher(String name, int age, String subject) {
		super(name,age);
		this.subject=subject;	
	}

	 
	 public static void main(String[] args){
		 Teacher details=new Teacher("Sarah", 35,"Mathematics");
		 System.out.println("Name: "+ details.name);
		 System.out.println("Age: "+ details.age);
		 System.out.println("Subject: "+details.subject); 
		 
	 }
}