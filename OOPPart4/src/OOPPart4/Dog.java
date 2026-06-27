package OOPPart4;

//Subclass for Animal


class Dog extends Animal {
	
	public void bark() {
		System.out.println("Woof Woof");
	}
	
public static void main(String[] args) {
	Dog myDog=new Dog();
	
	myDog.makeSound();
	myDog.bark();
	
	
	
}

}
