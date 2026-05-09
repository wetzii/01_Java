package aquarium;

public class Fish extends Animal{
	private int length;
	private boolean isPredator;
	
	public Fish(String name, int age, String type, int length, boolean isPredator) {
		super(name, age, type);
		this.length = length;
		this.isPredator = isPredator;
	}
	
	public int getLength() {return length;}
	public boolean isPredator() {return isPredator;}
	
	//TODO: equals() und toString()

}
