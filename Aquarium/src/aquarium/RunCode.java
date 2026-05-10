package aquarium;

import java.util.Scanner;
import java.util.InputMismatchException;

public class RunCode {
	private static Scanner scan = new Scanner(System.in);
	private static Aquarium aquarium;
	private static Fish searchFish = new Fish("Nemo", 3, "Clownfish", 10, false);
	//Bemerkung am Code Exception Handling könnte besser sein, hab sehr oft return verwenet obwohl Exceptions sinnvoller gewsen wären
    //Hatte Leider keine Zeit mehr es zu ändern
	public static void main(String[] args) {
		initializeAquarium();
		
		int choice = -1;
		while(choice != 0) {
            printMenu();
			try {
                choice = scan.nextInt(); 
                scan.nextLine();
                
                handleChoice(choice);
                
			} catch (InputMismatchException e) {
				System.out.println("gib bitte eine zahl ein");
				scan.nextLine();
			} catch (Exception e) {
				System.out.println("FEHLER: " + e.getMessage());
			}
		}
		System.out.println("Auf Wiedersehen!");
		scan.close();
	}
	
	private static void handleChoice(int choice) { //Nimmt Index zb vom Userinput und nimmt Verzweigung in Switch case
		try {
			switch(choice) {
				case 1:
					System.out.println("\n--- Alle Tanks ---");
					aquarium.showAllTanks();
					break;
					
				case 2:
					System.out.println("\n--- Tiere in Tank anzeigen ---");
					int tankIndex = getTankIndex();
					if(tankIndex >= 0) {
						Tank tank = aquarium.getTank(tankIndex);
						if(tank != null) {
							System.out.println("Tiere in " + tank + ":");
							tank.showAllAnimalsInTank();
						}
					}
					break;
					
				case 3:
					System.out.println("\n--- Anzahl der Tiere ---");
					aquarium.showNumberOfAnimalsInAllTanks();
					break;
					
				case 4:
					System.out.println("\n--- Tier zu Tank hinzufügen ---");
					addAnimalToTank();
					break;
					
				case 5:
					System.out.println("\n--- Tier per Index entfernen ---");
					removeAnimalByIndex();
					break;
					
				case 6:
					System.out.println("\n--- Alle Tiere eines Typs entfernen ---");
					removeAnimalsByType();
					break;
					
				case 7:
					System.out.println("\n--- Tank leeren ---");
					clearTank();
					break;
					
				case 8:
					System.out.println("\n--- Nach Nemo suchen (hardcodiert) ---");
					int searchTankIndex = getTankIndex();
					if(searchTankIndex >= 0) {
						Tank tank = aquarium.getTank(searchTankIndex);
						if(tank != null) {
							tank.searchAnimalInTank(searchFish);
						}
					}
					break;
					
				case 9:
					System.out.println("\n--- Alle Fische ---");
					showAllFish();
					break;
					
				case 10:
					System.out.println("\n--- Alle Reptilien ---");
					showAllReptiles();
					break;
					
				case 11:
					System.out.println("\n--- Giftige Reptilien ---");
					showPoisonousReptiles();
					break;
					
				case 12:
					System.out.println("\n--- Alle Säugetiere ---");
					showAllMammals();
					break;
					
				case 13:
					System.out.println("\n--- Tank nach Namen sortieren ---");
					sortTankByName();
					break;
					
				case 14:
					System.out.println("\n--- Tank nach Alter sortieren ---");
					sortTankByAge();
					break;
					
				case 15:
					System.out.println("\n--- Alle Staff-Mitglieder ---");
					aquarium.showAllStaff();
					break;
					
				case 16:
					System.out.println("\n--- Aufgaben eines Mitarbeiters ---");
					showStaffTasks();
					break;
					
				case 17:
					System.out.println("\n--- Aufgabe hinzufügen ---");
					addTaskToStaff();
					break;
					
				case 18:
					System.out.println("\n--- Aufgabe überprüfen ---");
					checkStaffTask();
					break;
					
				case 19:
					System.out.println("\n--- Aufgabe als erledigt markieren ---");
					completeStaffTask();
					break;
					
				case 20:
					System.out.println("\n--- Staff nach Namen sortieren ---");
					aquarium.sortStaffByName();
					aquarium.showAllStaff();
					break;
					
				case 0:
					// Exit-Option wird im main-Loop behandelt
					break;
					
				default:
					System.out.println("Ungültige Auswahl! Bitte 0-20 eingeben.");
			}
		} catch (Exception e) {
			System.out.println("FEHLER bei Auswahl!: " + e.getMessage());
		}
	}
	
	private static void initializeAquarium() { //Diese Methode füllt alles bzw erstellt alles
		aquarium = new Aquarium("Schönes Aquarium");
		
		// 4 TANKS ERSTELLEN
		Tank freshwaterTank = new Tank("Süßwasser Tank", 500, "Freshwater");
		Tank saltwaterTank = new Tank("Salzwasser Tank", 800, "Saltwater");
		Tank reptileTank = new Tank("Reptilien Tank", 400, "Tropical");
		Tank mammalTank = new Tank("Säugetier Tank", 1000, "Marine");
		
		// FISCHE HINZUFÜGEN
		freshwaterTank.addAnimalToTank(new Fish("Nemo", 3, "Clownfish", 10, false));
		freshwaterTank.addAnimalToTank(new Fish("Dory", 2, "Tang", 12, false));
		freshwaterTank.addAnimalToTank(new Fish("Bruce", 5, "Shark", 150, true));
		freshwaterTank.addAnimalToTank(new Fish("Bubble", 1, "Guppy", 3, false));
		freshwaterTank.addAnimalToTank(new Fish("Finn", 4, "Goldfish", 25, false));
		
		saltwaterTank.addAnimalToTank(new Fish("Jaws", 8, "Great White Shark", 600, true));
		saltwaterTank.addAnimalToTank(new Fish("Marlin", 6, "Clownfish", 15, false));
		saltwaterTank.addAnimalToTank(new Fish("Coral", 2, "Angelfish", 20, false));
		saltwaterTank.addAnimalToTank(new Fish("Reef", 3, "Parrotfish", 35, false));
		saltwaterTank.addAnimalToTank(new Fish("Wave", 1, "Seahorse", 5, false));
		
		// REPTILIEN HINZUFÜGEN
		reptileTank.addAnimalToTank(new Reptile("Scales", 7, "Python", 20, false));
		reptileTank.addAnimalToTank(new Reptile("Venom", 5, "Cobra", 15, true));
		reptileTank.addAnimalToTank(new Reptile("Shell", 10, "Turtle", 50, false));
		reptileTank.addAnimalToTank(new Reptile("Spike", 3, "Lizard", 8, false));
		reptileTank.addAnimalToTank(new Reptile("Poison", 6, "Viper", 12, true));
		
		// SÄUGETIERE HINZUFÜGEN
		mammalTank.addAnimalToTank(new Mammal("Flipper", 4, "Dolphin", 12, true));
		mammalTank.addAnimalToTank(new Mammal("Blubb", 2, "Seal", 8, true));
		mammalTank.addAnimalToTank(new Mammal("Wave", 6, "Whale", 4, true));
		mammalTank.addAnimalToTank(new Mammal("Splash", 3, "Otter", 15, true));
		mammalTank.addAnimalToTank(new Mammal("Finn", 5, "Manatee", 6, false));
		
		// TANKS ZUM AQUARIUM HINZUFÜGEN
		aquarium.addTank(freshwaterTank);
		aquarium.addTank(saltwaterTank);
		aquarium.addTank(reptileTank);
		aquarium.addTank(mammalTank);
		
		// STAFF ERSTELLEN UND HINZUFÜGEN
		Staff keeper1 = new Staff("Max Müller", 101, "Keeper");
		keeper1.addTask("Füttern der Fische");
		keeper1.addTask("Tank reinigen");
		keeper1.addTask("Wasserqualität prüfen");
		
		Staff keeper2 = new Staff("Julian Massong", 167, "Leiter");
		keeper2.addTask("Reptilien füttern");
		keeper2.addTask("Tiere für Miniwalk kontrollieren");
		
		Staff biologist = new Staff("Matthias Pichler", 223, "Biologist");
		biologist.addTask("Tiere untersuchen");
		biologist.addTask("Bericht schreiben");
		biologist.addTask("Wassertests durchführen");
		
		Staff guide = new Staff("Nino Schneider", 676, "Guide");
		guide.addTask("Führungen leiten");
		guide.addTask("Besucher informieren");
		
		aquarium.addStaff(keeper1);
		aquarium.addStaff(keeper2);
		aquarium.addStaff(biologist);
		aquarium.addStaff(guide);
		
	}
	
	private static int getTankIndex() {
		System.out.println("Verfügbare Tanks:");
		for(int i = 0; i < aquarium.tanks.size(); i++) {
			System.out.println(i + ": " + aquarium.tanks.get(i));  //Zeigt alle Tanks mit Index Wert an damit man nacher mit User input damit arbeiten kann
		}
		System.out.print("Tank-Index auswählen: ");
		try {
			int index = scan.nextInt();
			scan.nextLine();
			if(index < 0 || index >= aquarium.tanks.size()) { //Überprüft ob der Index gültig ist also ob er in der Range liegt
				System.out.println("Ungültiger Index!");
				return -1;
			}
			return index;

		} catch (InputMismatchException e) { //Wenn User zb Buchstaben eingibt
			System.out.println("Ungültige Eingabe!");
			scan.nextLine();
			return -1;
		}
	}
	
	private static void addAnimalToTank() { //Fügt tier in Tank ein
		System.out.println("Welche Art von tier");
		System.out.println("1: Fisch");
		System.out.println("2: Reptil");
		System.out.println("3: Säugetier");
		System.out.print("Auswahl: ");
		
        try {
			int type = scan.nextInt();
			scan.nextLine();
			
            //Abfrage nach Daten
			System.out.print("Name: ");
			String name = scan.nextLine();
			System.out.print("Alter: ");
			int age = scan.nextInt();
			scan.nextLine();
			System.out.print("Art: ");
			String animalType = scan.nextLine();
			
			int tankIndex = getTankIndex();
			if(tankIndex < 0) return;
			
			Tank tank = aquarium.getTank(tankIndex);
			if(tank == null) return; //Könnte man auch mit Exception lösen aber so ist so einfahcer
			
			Animal animal = null;
			
			switch(type) {
				case 1: // Fisch
					System.out.print("Länge: ");
					int length = scan.nextInt();
					System.out.print("Ist Räuber? (true/false): ");
					boolean isPredator = scan.nextBoolean();
					scan.nextLine();
					animal = new Fish(name, age, animalType, length, isPredator);
					break;
					
				case 2: // Reptil
					System.out.print("Gewicht (kg): ");
					int weight = scan.nextInt();
					System.out.print("Ist giftig? (true/false): ");
					boolean isPoisonous = scan.nextBoolean();
					scan.nextLine();
					animal = new Reptile(name, age, animalType, weight, isPoisonous);
					break;
					
				case 3: // Säugetier
					System.out.print("Atemfrequenz: ");
					int breathRate = scan.nextInt();
					System.out.print("Ist sozial? (true/false): ");
					boolean isSocial = scan.nextBoolean();
					scan.nextLine();
					animal = new Mammal(name, age, animalType, breathRate, isSocial);
					break;
					
				default:
					System.out.println("Ungültige Auswahl!");
					return;
			}
			
			tank.addAnimalToTank(animal);
			System.out.println(animal + " zu Tank hinzugefügt!");
			
		} catch (InputMismatchException e) {
			System.out.println("FEHLER: Ungültige Eingabe!");
			scan.nextLine();
		}
	}
	
	private static void removeAnimalByIndex() {
		int tankIndex = getTankIndex(); //Holt sich die Zahl vom Tank
		if(tankIndex < 0) return; //Check ob Gültig
		
		Tank tank = aquarium.getTank(tankIndex);
		if(tank == null) return;     //Danach nochmal checken ob der Tank existiert auch hier wäre es besser it Exception 
		
		try {
			System.out.print("Tier Index zum Entfernen: ");
			int animalIndex = scan.nextInt();
			scan.nextLine();
			tank.removeAnimalPerIndex(animalIndex);
			System.out.println("Tier entfernt!");
		} catch (InputMismatchException e) {
			System.out.println("FEHLER: Ungültige Eingabe!");
			scan.nextLine();
		} catch (Exception e) {
			System.out.println("FEHLER: Index existiert nicht!");
		}
	}
	
	private static void removeAnimalsByType() {
		int tankIndex = getTankIndex();
		if(tankIndex < 0) return;
		
		Tank tank = aquarium.getTank(tankIndex);
		if(tank == null) return;
		
		System.out.print("Tiertyp zum Entfernen: ");
		String type = scan.nextLine();
		tank.removeAllAnimalsWithSameType(type);
		System.out.println("Alle Tiere vom Typ '" + type + " entfernt!");
	}
	
	private static void clearTank() {
		int tankIndex = getTankIndex();
		if(tankIndex >= 0) {
			aquarium.clearSpecificTank(tankIndex);
		}
	}
	
	private static void showAllFish() {
		int tankIndex = getTankIndex();
		if(tankIndex >= 0) {
			Tank tank = aquarium.getTank(tankIndex);
			if(tank != null) {
				System.out.println("Fische in " + tank + ":");
				tank.showAllFishInTank();
			}
		}
	}
	
	private static void showAllReptiles() {
		int tankIndex = getTankIndex();
		if(tankIndex >= 0) {
			Tank tank = aquarium.getTank(tankIndex);
			if(tank != null) {
				System.out.println("Reptilien in " + tank + ":");
				tank.showAllReptilesInTank();
			}
		}
	}
	
	private static void showPoisonousReptiles() {
		int tankIndex = getTankIndex();
		if(tankIndex >= 0) {
			Tank tank = aquarium.getTank(tankIndex);
			if(tank != null) {
				System.out.println("Giftige Reptilien in " + tank + ":");
				tank.showPoisonousReptiles();
			}
		}
	}
	
	private static void showAllMammals() {
		int tankIndex = getTankIndex();
		if(tankIndex >= 0) {
			Tank tank = aquarium.getTank(tankIndex);
			if(tank != null) {
				System.out.println("Säugetiere in " + tank + ":");
				tank.showAllMammalsInTank();
			}
		}
	}
	
	private static void sortTankByName() {
		int tankIndex = getTankIndex();
		if(tankIndex >= 0) {
			Tank tank = aquarium.getTank(tankIndex);
			if(tank != null) {
				tank.sortTankByAnimalName();
				System.out.println("Tank nach Namen sortiert!");
				tank.showAllAnimalsInTank();
			}
		}
	}
	
	private static void sortTankByAge() {
		int tankIndex = getTankIndex();
		if(tankIndex >= 0) {
			Tank tank = aquarium.getTank(tankIndex);
			if(tank != null) {
				tank.sortTankByAnimalAge();
				System.out.println("Tank nach Alter sortiert!");
				tank.showAllAnimalsInTank();
			}
		}
	}
	
	private static void showStaffTasks() {
		System.out.println("Verfügbare Staff-Mitglieder:");
		for(int i = 0; i < aquarium.staff.size(); i++) {
			System.out.println(i + ": " + aquarium.staff.get(i));
		}
		System.out.print("Staff-Index auswählen: ");
		try {
			int index = scan.nextInt();
			scan.nextLine();
			Staff s = aquarium.getStaff(index);
			if(s != null) {
				System.out.println("Aufgaben von " + s.getName() + ":");
				s.showAllTasks();
			}
		} catch (InputMismatchException e) {
			System.out.println("FEHLER: Ungültige Eingabe!");
			scan.nextLine();
		}
	}
	
	private static void addTaskToStaff() {
		System.out.println("Verfügbare Staff-Mitglieder:");
		for(int i = 0; i < aquarium.staff.size(); i++) {
			System.out.println(i + ": " + aquarium.staff.get(i));
		}
		System.out.print("Staff-Index auswählen: ");
		try {
			int index = scan.nextInt();
			scan.nextLine();
			Staff s = aquarium.getStaff(index);
			if(s != null) {
				System.out.print("Neue Aufgabe: ");
				String task = scan.nextLine();
				s.addTask(task);
				System.out.println("Aufgabe hinzugefügt!");
			}
		} catch (InputMismatchException e) {
			System.out.println("FEHLER: Ungültige Eingabe!");
			scan.nextLine();
		}
	}
	
	private static void checkStaffTask() {
		System.out.println("Verfügbare Staff Mitglieder:");
		for(int i = 0; i < aquarium.staff.size(); i++) {
			System.out.println(i + ": " + aquarium.staff.get(i));
		}
		System.out.print("Staff-Index auswählen: ");
		try {
			int index = scan.nextInt();
			scan.nextLine();
			Staff s = aquarium.getStaff(index);
			if(s != null) {
				System.out.print("Aufgabe zum Überprüfen: ");
				String task = scan.nextLine();
				s.hasTask(task);
			}
		} catch (InputMismatchException e) {
			System.out.println("FEHLER: Ungültige Eingabe!");
			scan.nextLine();
		}
	}
	
	private static void completeStaffTask() {
		System.out.println("Verfügbare Staff Mitglieder:");
		for(int i = 0; i < aquarium.staff.size(); i++) {
			System.out.println(i + ": " + aquarium.staff.get(i));
		}
		System.out.print("Staff-Index auswählen: ");
		try {
			int index = scan.nextInt();
			scan.nextLine();
			Staff s = aquarium.getStaff(index);
			if(s != null) {
				System.out.print("Erledigte Aufgabe: ");
				String task = scan.nextLine();
				s.completeTask(task);
				System.out.println("ufgabe als erledigt markiert!");
			}
		} catch (InputMismatchException e) {
			System.out.println("FEHLER: Ungültige Eingabe");
			scan.nextLine();
		}
	}
    public static void printMenu(){
        System.out.println("\n====== MENU ======");
                System.out.println("--- Tanks ---");
                System.out.println(" 1  Show all tanks");
                System.out.println(" 2  Show animals in a tank");
                System.out.println(" 3  Show number of animals in all tanks");
                System.out.println(" 4  Add animal to a tank");
                System.out.println(" 5  Remove animal by index");
                System.out.println(" 6  Remove all animals of a type");
                System.out.println(" 7  Clear a specific tank");
                System.out.println(" 8  Search animal in tank (Nemo suchen)");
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
                System.out.print("Eingabe: ");
    }
}