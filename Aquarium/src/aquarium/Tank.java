package aquarium;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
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
		this.animals = new ArrayList<>();
	}
	
	public void addAnimalToTank(Animal a) {
		animals.add(a);
	}
	
	public Animal getAnimalInTank(int index) {
		return animals.get(index);
	}
	
	public void removeAnimalPerIndex(int index) {
	animals.remove(index);
	}
	
	public void removeAllAnimalsWithSameType(String type) {
		Iterator<Animal> it = animals.iterator();
		while(it.hasNext()) {
			Animal a = it.next();
			if(a.getType().equals(type)) {
				it.remove();
			}
		}
	}
	
	public void searchAnimalInTank(Animal a) {
		for(Animal an: animals){
			if(an.equals(a)){
				System.out.println("Tier gefunden: " + an);
			}
		}
	}
	
	public void showAllAnimalsInTank() {
		for(Animal a: animals) {
			System.out.println(a);
		}
	}
	
	public void showAllFishInTank() {
		for (Animal a: animals) {
			if(a instanceof Fish) {
				System.out.println(a);
			}
		}
	}
	
	public void showAllReptilesInTank() {
		for (Animal a: animals) {
			if(a instanceof Reptile) {
				System.out.println(a);
			}
		}
	}
	
	public void showPoisonousReptiles() {
		for (Animal a: animals) {
			if(a instanceof Reptile) {
				Reptile r = (Reptile) a;
				if(r.isPoisonous()) {
					System.out.println(r);
				}
			}
		}
	}
	
	public void showAllMammalsInTank() {
		for (Animal a: animals) {
			if(a instanceof Mammal) {
				System.out.println(a);
			}
		}
	}
	
	public int getNumberOfAllAnimalsInTank() {
		return animals.size();
	}
	
	public void sortTankByAnimalName() {
		Collections.sort(animals);
	}
	
	public void sortTankByAnimalAge() {
    Collections.sort(animals, new Comparator<Animal>() {
        @Override
        public int compare(Animal a, Animal b) {
            return Integer.compare(a.getAge(), b.getAge());
        }
    });
}
	
	@Override
	public boolean equals(Object obj) {
		if (obj == this) return true;
		if (obj == null) return false;
		if(obj.getClass() != this.getClass()) return false;
		
		Tank otherObj = (Tank) obj;
		return this.name.equals(otherObj.name) && this.volumeLiters == otherObj.volumeLiters && this.waterType.equals(otherObj.waterType);
	}
	@Override
	public String toString() {
		return "Tank: " + name + ", Volume: " + volumeLiters + "l, Water Type: " + waterType;
	}
}
