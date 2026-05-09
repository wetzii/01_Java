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
	
	//TODO: equals() und toString()
	
}
