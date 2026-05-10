package aquarium;

public class Reptile extends Animal{
	private int weight;
	private boolean isPoisonous;
	
	public Reptile(String name, int age, String type, int weight, boolean isPoisonous) {
		super(name, age, type);
		this.weight = weight;
		this.isPoisonous = this.isPoisonous;
	}
	
	public int getWeight() {return weight;}
	public boolean isPoisonous() {return isPoisonous;}
	
	@Override
	public int hashCode() {
		int multiplier = 31;
		int hash = super.hashCode();
		
		hash = multiplier * hash + weight;
		hash = multiplier * hash + Boolean.hashCode(isPoisonous);
		return hash;
	}
	
	@Override
	public boolean equals(Object obj) {
		if (obj == this) return true;
		if (obj == null) return false;
		if(obj.getClass() != this.getClass()) return false;
		
		Reptile otherObj =(Reptile) obj;

		if(!super.equals(otherObj)) return false;
		return otherObj.weight == this.weight && otherObj.isPoisonous == this.isPoisonous;
	}
}
