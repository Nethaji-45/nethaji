package metro;

import java.util.Scanner;

public class Tickets {
	
	String passenger;
	int age;
	
	
	
	Tickets(){
		this.passenger=passenger;
		this.age=age;
		
		
	}
	public void method() {
		
		
		
	}
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		Tickets s1=new Tickets();
		s1.method();
		
		System.out.println("enter the name:");
		String passenger=sc.nextLine();
		
		System.out.println("enter the age:");
		int age=sc.nextInt();
		
		System.out.println("choose the transport  1.metro  2.localtrain  3.bus");
		int choosetransport=sc.nextInt();
		
		System.out.println("1.airport-central(27km)-----2.airport-saidpet(8km)----3.saidpet-teynampet(2km) ----4.saidpet-nandhaanam(1.5km)------  ");
		int distance=sc.nextInt();
		
		int fare1=(int) (27*5/1.5);
		int fare2=(int) (8*5/1.3);
		int fare3=(int) (2*5*2);
		int fare4=(int) (1.5*5*2.7);
		switch(distance) {
		
		case 1:
			System.out.println("airport-central(27km)"+"/n"+fare1);
			break;
		case 2:
			System.out.println("airport-saidpet(8km)"+"/n"+fare2);
			break;
			
		case 3:
			System.out.println("saidpet-teynampet(2km)"+"/n"+fare3);
			break;
			
		case 4:
			System.out.println("saidpet-namdhanam(1.5km)"+"/n"+fare4);
			break;
		
		}
		
		
	}
	
	


}
