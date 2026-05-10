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
	
	@Override
	public boolean equals(Object obj) {
		if (obj == this) return true;
		if (obj == null) return false;
		if(obj.getClass() != this.getClass()) return false;
		
		Mammal otherObj =(Mammal) obj;

		if(!super.equals(otherObj)) return false;
		return otherObj.breathRate == this.breathRate && otherObj.isSocial == this.isSocial;
	}
	@Override
	public int hashCode() {
		int multiplier = 31;
		int hash = super.hashCode();
		
		hash = multiplier * hash +breathRate;
		hash = multiplier * hash + Boolean.hashCode(isSocial);
		return hash;
	}
}
