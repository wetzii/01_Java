package space_Wetzlhuetter;

public interface Maintable {
	public abstract boolean needsMaintenance();
	public abstract double calculateMaintenanceCost();
	public abstract String  getMaintenanceDeadline();	
}
