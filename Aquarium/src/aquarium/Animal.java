package aquarium;

import java.util.Objects;

public class Animal implements Comparable<Animal>{
	private String name;
	private int age;
	private String type;
	
	public Animal(String name, int age, String type) {
		this.name = name;
		this.age = age;
		this.type = type;
	}
	
	public String getName() {return name;}
	public int getAge() {return age;}
	public String getType() {return type;}

    @Override
    public String toString() {
        return super.toString();
    }

    @Override
    public boolean equals(Object obj) {
       if (obj == this) return true;
	   if (obj == null) return false;
	   if(obj.getClass() != this.getClass()) return false;

	   Animal otherObj =(Animal) obj;

	   return this.name.equals(otherObj.name) 
	   && this.age == otherObj.age 
	   && this.type.equals(otherObj.type);
	   
    }

    @Override
    public int hashCode() {
        return Objects.hash(this);
    }
	
	@Override
	public int compareTo(Animal a) {
		return this.name.compareTo(a.getName());
	}
	
}
