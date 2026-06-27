package OOPPart4;

//subclass for Vehicle
class Car extends Vehicle {
	String model;
	
	
	 Car(String brand,int year,String model){
		super(brand,year);
		this.model=model;
	}
	
	
public static void main(String[] args){
	Car myCar=new Car("Range Rover",2026,"Descover");
	System.out.println("Brand: "+ myCar.brand);
	System.out.println("Year: "+myCar.year);
	System.out.println("Model: "+myCar.model);
}

}
  