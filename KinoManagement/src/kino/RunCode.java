package kino;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class RunCode {
	public static ArrayList<Hall> halls = new ArrayList<Hall>();  
	public static Scanner scan = new Scanner(System.in);
	static Cinema cinema = new Cinema("Dieselkino", "Kapfenberg");
	
	
	public static void main(String[] args) {
		setupHall();
		printMenu();
		printLogo("Wilkommen");
		pickFilm();
		
	}
	//_________------------_______________------------________
	//++++++++++           Create Methoden               ++++++++
	//_________------------_______________------------________
	
	public static void setupHall() {
		cinema.getAvailableHalls().add(new Hall(1, "Halle 1", 50, cinema));
		cinema.getAvailableHalls().add(new Hall(2, "Halle 2", 59, cinema));
		cinema.getAvailableHalls().add(new Hall(3, "Halle 3", 52, cinema));
		
		cinema.addFilm(new Film("Fight Club",12, 1999, 140));
	}
	//_________------------_______________------------________
	//++++++++++           Abfrage Methoden               ++++++++
	//_________------------_______________------------________
	public static Film pickFilm() {
	    // WICHTIG: Falls die Liste leer ist, abfangen
	    if (cinema.getAllFilms().isEmpty()) {
	        System.out.println("Momentan sind keine Filme im System.");
	        return null;
	    }

	    for (int i = 0; i < cinema.getAllFilms().size(); i++) {
	        System.out.println((i + 1) + ".  --" + cinema.getAllFilms().get(i));
	    }

	    int index = -1;
	    System.out.println("Gib die Zahl vom gewünschten Film ein: ");

	    while (true) {
	    	System.out.println("Eingabe:");
	        try {
	            index = scan.nextInt() - 1;

	            if (index >= cinema.getAllFilms().size() || index < 0) {
	                throw new ChoiceNotInRangeException("Liegt nicht im Wert");
	            }
	            break; 
	        } catch (InputMismatchException e) {
	            System.out.println("FEHLER: Falscher Datentyp. Bitte eine Zahl eingeben:");
	            scan.next(); // WICHTIG: Den falschen Input aus dem Scanner löschen!
	        } catch (ChoiceNotInRangeException e) {
	            System.out.println("FEHLER: Eingabe liegt nicht im erlaubten Bereich!");
	        }
	        
	    }
	    return cinema.getAllFilms().get(index);
	}
	//_______------------_______________------------________
	//++++++++++           Logik Methoden               ++++++++
	//_________------------_______________------------________
	public static void showAllHall() {
		System.out.println("Verfügbare Halls:");
		for(Hall h: cinema.getAvailableHalls()){
			System.out.println(h);
		}
		System.out.println("Nicht vrfügbare Halls:");
		for(Hall h: cinema.getRenovatedHalls()){
			System.out.println(h);
		}
	}
	public static void addFilmToRepo() {
		cinema.addFilm(pickFilm());
	}
	public static void addFilmToHall() {
		 
	}
	//_________------------_______________------------________
	//++++++++++           Print Methoden               ++++++++
	//_________------------_______________------------________
	public static void printMenu() {
		System.out.println("01 -- Alle Säle anzeigen");
		System.out.println("02 -- Film zum Repertoire hinzugügen");
		System.out.println("03 -- Film einem Saal zuweisen");
		System.out.println("04 -- Film aus einem Saal entfernen");
		System.out.println("05 -- Programm eines Saals anzeigen (sortiert nach FSK)");
		System.out.println("06 -- Kunde registriere");
		System.out.println("07 -- Alle Säle anzeigen");
		System.out.println("08 -- Einlass — Kunde betritt Saal");
		System.out.println("09 -- Vorstellung beenden (Saal räumen)");
		System.out.println("10 -- Saal zufällig in Renovierung schicken");
		System.out.println("11 -- 1 - Zufälligen Renovierungssaal freigeben");
		System.out.println("00 -- BEEENDEN");
		
	}
	private static void printLogo(String text) {
		System.out.println("  ______   _______ _____ ____ ___ _   _ _____ __  __    _    \r\n"
				+ " | __ ) \\ / /_   _| ____/ ___|_ _| \\ | | ____|  \\/  |  / \\   \r\n"
				+ " |  _ \\\\ V /  | | |  _|| |    | ||  \\| |  _| | |\\/| | / _ \\  \r\n"
				+ " | |_) || |   | | | |__| |___ | || |\\  | |___| |  | |/ ___ \\ \r\n"
				+ " |____/ |_|   |_| |_____\\____|___|_| \\_|_____|_|  |_/_/   \\_\\\r\n"
				+ "                                                             ");
		System.out.println("---------------" + text + "---------------");

	}
	public static void printLine() {
		System.out.println("---------------------------------------------------------------");
	}
}
