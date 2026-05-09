package aquarium;

import java.util.ArrayList;

public class Aquarium {
	private String name;
	public ArrayList<Staff> staff; 
	public ArrayList<Tank> tanks;
	
	public Aquarium(String name) {
		this.name = name;
		staff = new ArrayList<>();
		tanks = new ArrayList<>();
	}
	
	public void addTank(Tank t) {
		//TODO
	}
	
	public Tank getTank(int index) {
		//TODO
		return null;
	}
	
	public void showAllTanks() {
		//TODO
	}
	
	public void addStaff(Staff staff) {
		//TODO
	}
	
	public Staff getStaff(int index) {
		//TODO
		return null;
	}
	
	public void showAllStaff() {
		//TODO
	}
	
	public void showNumberOfAnimalsInAllTanks() {
		//TODO
	}
	
	public void clearSpecificTank(int index) {
		//TODO remove all Animals in this tank (Collection Method)
	}
	
	public void sortStaffByName() {
		//TODO
	}
}
