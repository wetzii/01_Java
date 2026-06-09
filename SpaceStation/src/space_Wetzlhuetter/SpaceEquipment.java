package space_Wetzlhuetter;


public class SpaceEquipment implements Comparable<SpaceEquipment>, Maintable{
	// countEquipmentIds
//• equipmentId (Start bei 667)
//• name
//• responsibleEngineer
//• safetyLevel
//• operatingHours 
	private static int currentID = 667;
	private int personalID;
	private String nameString;
	private String reposibleEngineer;
	private int safetyLevel;
	private int operatingHours;
	
	public SpaceEquipment(String nameString, String reposibleEngineer, int safetyLevel, int operatingHours) {
		this.personalID = currentID;
		currentID++;
		this.nameString = nameString;
		this.reposibleEngineer = reposibleEngineer;
		this.safetyLevel = safetyLevel;
		this.operatingHours = operatingHours;
	}
	public static int getCurrentID() {
		return currentID;
	}
	public int getPersonalID() {
		return personalID;
	}
	public String getNameString() {
		return nameString;
	}
	public String getReposibleEngineer() {
		return reposibleEngineer;
	}
	public int getSafetyLevel() {
		return safetyLevel;
	}
	public int getOperatingHours() {
		return operatingHours;
	}
	@Override
    public int compareTo(SpaceEquipment other) {
        // 1- Safty absteigend
        int result = Integer.compare(other.safetyLevel, this.safetyLevel);
        if (result != 0) return result;
        // 2- name alphabetisch
        result = this.nameString.compareTo(other.nameString);
        if (result != 0) return result;
        // 3- ID aufsteigens aufsteigend
        return Integer.compare(this.personalID, other.getPersonalID());
    }
	@Override //Bei diesen Methoden werden immer Standartwerte genomme ich sollte das nacher Noch Overriden und neu machen in den Childklassen
	public boolean needsMaintenance() {
		return false;
	}
	@Override
	public double calculateMaintenanceCost() {
		return 0;
	}
	@Override
	public void setDeadLine(String dateString) {
	//Einfach leer ,uss dann  halt bei anderen erst was machen jetzt noch nivht
		
	}
	@Override
	public String toString() {
		return "ID: " + personalID + "\nName: " + nameString + "\nZuständiger Engineer: "
				+ reposibleEngineer + "\nSicherheitslevel: " + safetyLevel + "\n Zeit im Betrieb: " + operatingHours;
	}
	
}