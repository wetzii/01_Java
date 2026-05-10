package aquarium;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Aquarium {
	private String name;
	public ArrayList<Staff> staff; 
	public ArrayList<Tank> tanks;
	
	public Aquarium(String name) {
		this.name = name;
		staff = new ArrayList<>();
		tanks = new ArrayList<>();
	}
	public String getName() { return name; }
	
	public void addTank(Tank t) {
		tanks.add(t);
	}
	
	public Tank getTank(int index) {
		try {
			return tanks.get(index);
		} catch (IndexOutOfBoundsException e) {
			System.out.println("Fehler: Tank mit Index " + index + " existiert nicht!");
			return null;
		}
	}
	
	public void showAllTanks() {
		if(tanks.isEmpty()) {
			System.out.println("Keine Tanks vorhanden!");
			return;
		}
		for (Tank t : tanks) {
			System.out.println(t);
		}
	}
	
	public void addStaff(Staff s) {
		staff.add(s);
	}
	
	public Staff getStaff(int index) {
		try {
			return staff.get(index);
		} catch (IndexOutOfBoundsException e) {
			System.out.println("Fehler: Staff mit Index " + index + " existiert nicht!");
			return null;
		}
	}
	
	public void showAllStaff() {
		if(staff.isEmpty()) {
			System.out.println("Keine Staff-Mitglieder vorhanden!");
			return;
		}
		for (Staff s : staff) {
			System.out.println(s);
		}
	}
	
	public void showNumberOfAnimalsInAllTanks() {
		int totalAnimals = 0;
		for (Tank t : tanks) {
			totalAnimals += t.getNumberOfAllAnimalsInTank();
		}
		System.out.println("Gesamtzahl der Tiere in allen Tanks: " + totalAnimals);
	}
	
	public void clearSpecificTank(int index) {
		try {
			Tank t = tanks.get(index);
			while (t.getNumberOfAllAnimalsInTank() > 0) {
				t.removeAnimalPerIndex(0);
			}
			System.out.println("Tank " + t + " wurde geleert!");
		} catch (IndexOutOfBoundsException e) {
			System.out.println("Fehler: Tank mit Index " + index + " existiert nicht!");
		}
	}
	
	public void sortStaffByName() {
		Collections.sort(staff, new Comparator<Staff>() {
			@Override
			public int compare(Staff s1, Staff s2) {
				return s1.getName().compareTo(s2.getName());
			}
		});
	}
	
	@Override
	public String toString() {
		return "Aquarium: " + name + " [Tanks: " + tanks.size() + ", Staff: " + staff.size() + "]";
	}
}