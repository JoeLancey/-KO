package lab_exam;
import java.util.*;
public class ware_house {

	private static ArrayDeque <item>itemstack = new ArrayDeque<>();
	private static ArrayDeque <truck>truckqueue = new ArrayDeque<>();
	private static Scanner s = new Scanner(System.in);



	public static void main(String[] args) {

		int ops;
        while  (true) {
		System.out.println("\n"
				+ "[1]Store item \n"
				+ "[2]View warehouse stack \n"
				+ "[3]Register arriving truck\n"
				+ "[4]View waiting trucks \n"
				+ "[5]Load next truck\n"
				+ "[0]EXit"
				+ "\n Choice:  ");
		ops = s.nextInt();	

		switch (ops) {
		case 1:
		   storeitem();
		   break;
		case 2:
			viewstack();
			break;
		case 3:
			registertruck();
			break;
		case 4:
			viewtrucks();
			break;
		case 5:
			Loadtruck();
		}


	}
	}


	private static void Loadtruck() {
		
			if (itemstack.isEmpty() || truckqueue.isEmpty()) {
				
				System.out.println(" ");
			}
			
		    System.out.println("===== LOADED TRANSACTIONS ===== \n");
			System.out.println(itemstack.pop() + "  loaded to  " + truckqueue.poll());
			System.out.println("Waitng trucks "  + truckqueue);
			System.out.println("Remaining items " + truckqueue);
			
	
			
		}
		
		

	private static void viewtrucks() {
		System.out.println("\n===== WAITING TRUCKS ===== ");
		
		for (truck t : truckqueue) {
			System.out.println(t);
						
		}	
		System.out.println("REAR");
		
	}



	private static void registertruck() {
		System.out.println("\nEnter plate number: ");
		String plate = s.next();
		
		System.out.println("\nEnter driver name: ");
		String driver = s.next();
		
		
		truck t = new truck(plate,driver);
		truckqueue.offer(t);
		System.out.println("\nREGISTERED TRUCK SUCCESSFULLY!");
		
		
		
	}



	private static void viewstack() {
		System.out.println("\n====== ITEM  =====");
		for (item i : itemstack) {
			System.out.println(i);
			
		}
		System.out.println("Bottom");
	}



	private static void storeitem() {
		System.out.println("\nEnter item code: ");
		String code = s.next();
		
		System.out.println("\nEnter item name: ");
		String name = s.next();
		
		System.out.println("\nEnter quantity:");
		int quant = s.nextInt();
		
		item i = new item (code,name,quant);
		itemstack.push(i);
		System.out.println("\nSTORED COMPLETED");
		
		
	}
}
