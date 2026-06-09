package space_Wetzlhuetter;

public interface Maintable {
	boolean needsMaintenance();
	double calculateMaintenanceCost();
	void setDeadLine(String dateString);	
}
