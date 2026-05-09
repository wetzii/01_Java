package aquarium;

import java.util.ArrayList;
import java.util.Iterator;

public class Tank {
	private String name;
	private int volumeLiters;
	private String waterType;
	private ArrayList<Animal> animals; //all Animals in Tank (Fish, Reptile and Mammals)
	
	public Tank(String name, int volumeLiters, String waterType) {
		this.name = name;
		this.volumeLiters = volumeLiters;
		this.waterType = waterType;
	}
	
	public void addAnimalToTank(Animal a) {
		animals.add(a);
	}
	
	public Animal getAnimalInTank(int index) {
		return animals.get(index);
	}
	
	public void removeAnimalPerIndex(int index) {
		Iterator<Animal> it = animals.iterator();

		if(it.hasNext() && animals.get(it).equals(name)){

		}
	}
	
	public void removeAllAnimalsWithSameType(String type) {
		//TODO
	}
	
	public void searchAnimalInTank(Animal a) {
		//TODO
	}
	
	public void showAllAnimalsInTank() {
		//TODO
	}
	
	public void showAllFishInTank() {
		//TODO
	}
	
	public void showAllReptilesInTank() {
		//TODO
	}
	
	public void showPoisonousReptiles() {
		//TODO
	}
	
	public void showAllMammalsInTank() {
		//TODO
	}
	
	public int getNumberOfAllAnimalsInTank() {
		//TODO
		return 0;
	}
	
	public void sortTankByAnimalName() {
		//TODO 
	}
	
	public void sortTankByAnimalAge() {
		//TODO alternavtive sorting: use Comparator
	}
	
	//TODO: equals() und toString()
}
