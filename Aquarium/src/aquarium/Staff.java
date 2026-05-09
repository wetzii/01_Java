package aquarium;

import java.util.ArrayList;

public class Staff {
	private String name;
	private int staffNr;
	private String role;				//Rolle der angestellten Person z.B.:Keeper, Biologist, Guide
	private ArrayList<String> tasks;	//Aufgaben, die eine angestellte Person im Aquarium zu erledigen hat
	
	public Staff(String name, int staffNr, String role) {
		//TODO
	}
	
	public String getName() {return name;}
	public int getStaffNr() {return staffNr;}
	public String getRole() {return role;}
	
	public void showAllTasks() {
		//TODO
	}
	
	public void addTask(String task) {
		//TODO
	}
	
	public void hasTask(String task) {
		//TODO check if Staff has this task
	}
	
	public void completeTask(String task) {
		//TODO remove completed Task
	}
	
	//TODO: equals() und toString()
	
}
