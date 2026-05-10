package aquarium;

import java.util.ArrayList;
import java.util.Objects;

public class Staff {
	private String name;
	private int staffNr;
	private String role;				//Rolle der angestellten Person z.B.:Keeper, Biologist, Guide
	private ArrayList<String> tasks;	//Aufgaben, die eine angestellte Person im Aquarium zu erledigen hat
	
	public Staff(String name, int staffNr, String role) {
		this.name = name;
		this.staffNr = staffNr;
		this.role = role;
		tasks = new ArrayList<>();
	}
	
	public String getName() {return name;}
	public int getStaffNr() {return staffNr;}
	public String getRole() {return role;}
	
	public void showAllTasks() {
		for(String task : tasks) {
			System.out.println(task);
		}
	}
	
	public void addTask(String task) {
		tasks.add(task);
	}
	
	public void hasTask(String task) {
		if(tasks.contains(task)){
			System.out.println("Der Mitarbeiter " + name + " hat die Aufgabe: " + task	);
		}
		else {
			System.out.println("Der Mitarbeiter " + name + " hat nichz die Aufgabe: " + task);
		}
	}
	
	public void completeTask(String task) {
		tasks.remove(task);
	}
	
	@Override
	public boolean equals(Object obj) {
		if (obj == this) return true;
		if (obj == null) return false;
		if(obj.getClass() != this.getClass()) return false;
		
		Staff otherObj = (Staff) obj;
		return this.name.equals(otherObj.name) && this.staffNr == otherObj.staffNr;
	}
	@Override
	public int hashCode() {
		return Objects.hash(this);
	}
}
