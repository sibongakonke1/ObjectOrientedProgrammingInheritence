package OOPPart4;

//Subclass for phone

class Smartphone extends Phone {
	String operatingSystem;
	
	Smartphone(String brand,int price,String operatingSystem){
		super(brand,price);
		this.operatingSystem=operatingSystem;
	}
	
	
	
	public static void main(String[] args){
		Smartphone details=new Smartphone("iPhone 17 Promax",30000,"IOS");	
		System.out.println("Brand: "+ details.brand);
		System.out.println("Price: "+ details.price);
		System.out.println("Operating Syatem "+details.operatingSystem);
		
		
	}

}
