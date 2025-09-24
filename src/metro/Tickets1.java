package metro;

import java.util.Scanner;

public class Tickets1 {
	int Distance,age,id;
	String name,destination,source,count,transport;
	float rate;
	static Scanner sc =new Scanner(System.in);
	
Tickets1(){
	System.out.println("Welcome to Ticket Booking Platform");
	
	
	System.out.println("Enter Passenger Name");
	name =sc.next();
	
	System.out.println("Enter Passenger Age");
	age =sc.nextInt();
	sc.nextLine();
	System.out.println("Enter the Source");
	source=sc.nextLine();
	
	
	System.out.println("Enter the Destination ");
	destination =sc.next();
	System.out.println("Enter the Distance (km)");
    Distance =sc.nextInt();
    ticketcounter();
    Fare();
    TicketId();
    display();
    
	}
 public void ticketcounter() {
	
	 
	 System.out.println("Which is you are Comfort For Travelling(1.Metro,2.Local Train,3.Bus)");
	 
	 int choice =sc.nextInt();
	switch(choice) {
	case 1:
		 rate=2.5f;
		System.out.println("Your Choice is Metro");
		transport="Metro";
		break;
	case 2:
		rate =2.3f;
		System.out.println("Your Choice is Local Train");	
		transport="Local Train";
		break;
	case 3:
		rate=3.2f;
		System.out.println("Your Choice is Bus");
		transport="Bus";
		break;
		default:
			System.out.println("Wrong choice");
			ticketcounter();
	}
	}
	
	public void Fare(){
		rate +=rate*Distance;
	}
	
	public void TicketId(){
		
		id=(int)(Math.random()*100000);
		
	}
	
	void display() {
		System.out.println("\n----------------Welcome to Nethaji Booking Systems------------");
		
		System.out.println("\nTICKET ID :" + id);
		
		System.out.println("\nPassenger Name :"+name);
		
		System.out.println("\nPassenger Age :"+age);
		
		System.out.println("\nSource :"+ source);
		
		System.out.println("\nDestination :"+destination);
		
		System.out.println("\nTransport :"+transport);	
		
		System.out.println("\ntotalcost is "+rate);
		
		
		System.out.println("\n----Thanking you----");
		ExtTick();
		
		
		
	}
	
	public void ExtTick() {
		
		System.out.println("\nDo you want to print another ticket(y/n)");
		String ano =sc.next();
		if(ano.equals("y")) {
			Tickets1 obj =new Tickets1();
		}
		else {
			System.out.println("Exited");
		}	
	}
	public static void main(String[] args) {
	
				Tickets1 obj =new Tickets1();
				
				
		sc.close();
		// TODO Auto-generated method stub
	}
	

}
