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
	@Override
	public boolean equals(Object obj) {
		if (obj == this) return true;
		if (obj == null) return false;
		if(obj.getClass() != this.getClass()) return false;
		return length == length && isPredator == isPredator;
	}
	@Override
	public int hashCode() {
		int multiplier = 31;
		int hash = super.hashCode();
		
		hash = multiplier * hash + length;
		hash = multiplier * hash + Boolean.hashCode(isPredator);
		return hash;
	}
	
	@Override
	public String toString() {
		return super.toString() + "Länge "+ length + "\nIs Predator: " + isPredator;
	}
}
