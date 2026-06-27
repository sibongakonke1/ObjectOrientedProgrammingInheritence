package OOPPart4;

import java.util.Scanner;

//Subclass for BankAccount

class SavingsAccount extends BankAccount{
	
	
	SavingsAccount(String accountHolder, int balance){
		super(accountHolder,balance);
	}
	
	
	/*This method could have been use if we wanted to prompt input
	 * 
	 * public int addInterest(){
		Scanner scan=new Scanner(System.in);
		System.out.println("How much is the interes?");
		int InterestAmount=scan.nextInt();	
		return balance+=InterestAmount;				
	}
	_*/
	
	
	//Since we are not prompting input, the bank is providing user with input, we use this method
	public int addInterest(int interestAmount) {
		return balance+= interestAmount;
		
	}
	
	public static void main(String[] args) {
		SavingsAccount myInterest=new SavingsAccount("John",70000);
		System.out.println("Account Hoder Name: "+ myInterest.accountHolder);
		System.out.println("Balance: "+myInterest.balance);
		System.out.println("Balance including Additional Interest: "+ myInterest.addInterest(3000));		
		
	}
	
	
}
