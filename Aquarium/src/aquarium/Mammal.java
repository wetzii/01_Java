package aquarium;

public class Mammal extends Animal{
	private int breathRate;
	private boolean isSocial;
	
	public Mammal(String name, int age, String type, int breathRate, boolean isSocial) {
		super(name, age, type);
		this.breathRate = breathRate;
		this.isSocial = isSocial;
	}
	
	public int getBreathRate() {return breathRate;}
	public boolean isSocial() {return isSocial;}
	
	//TODO: equals() und toString()
}
