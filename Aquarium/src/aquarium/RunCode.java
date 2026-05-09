package aquarium;

import java.util.Scanner;

public class RunCode {
	private static Scanner scan = new Scanner(System.in);
	
	public static void main(String[] args) {
		//Dies Methoden aus den einzelnen Klassen sollen im Menü für den User verwendbar sein,
		//Sie können jedoch den RunCode und das Menü beliebig anpassen! 
		//Das Folgende ist nur ein Vorschlag und ein Hinweis, was abgedeckt sein soll.
		
		//Halten Sie diese Klasse so kurz wie möglich.
		
		//Vergessen Sie nicht auf Exception Handling!!!
		
		int choice = -1;
		while(choice != 0) {
			System.out.println("\n====== MENU ======");
            System.out.println("--- Tanks ---");
            System.out.println(" 1  Show all tanks");
            System.out.println(" 2  Show animals in a tank");
            System.out.println(" 3  Show number of animals in all tanks");
            System.out.println(" 4  Add animal to a tank");
            System.out.println(" 5  Remove animal by index");
            System.out.println(" 6  Remove all animals of a type");
            System.out.println(" 7  Clear a specific tank");
            System.out.println(" 8  Search animal in tank");
            System.out.println(" 9  Show only fish");
            System.out.println("10  Show only reptiles");
            System.out.println("11  Show poisonous reptiles");
            System.out.println("12  Show only mammals");
            System.out.println("13  Sort tank by animal name");
            System.out.println("14  Sort tank by animal age");
            System.out.println("--- Staff ---");
            System.out.println("15  Show all staff");
            System.out.println("16  Show tasks of a staff member");
            System.out.println("17  Add task to staff member");
            System.out.println("18  Check if staff has a task");
            System.out.println("19  Mark task as completed");
            System.out.println("20  Sort staff by name");
            System.out.println(" 0  Exit");
            System.out.print("Choice: ");
            choice = scan.nextInt(); 
            scan.nextLine();
		}
	}
}
