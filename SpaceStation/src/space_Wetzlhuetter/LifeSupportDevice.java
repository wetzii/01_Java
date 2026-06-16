package space_Wetzlhuetter;

public class LifeSupportDevice extends SpaceEquipment implements Maintable {
    
    private String supportedResource;
    private boolean criticalSystem;

    public LifeSupportDevice(String nameString, String responsibleEngineer, int safetyLevel, int operatingHours, String supportedResource, boolean criticalSystem) {
        super(nameString, responsibleEngineer, safetyLevel, operatingHours);
        this.supportedResource = supportedResource;
        this.criticalSystem = criticalSystem;
    }

    // Getter
    public String getSupportedResource() {
        return supportedResource;
    }

    public boolean isCriticalSystem() {
        return criticalSystem;
    }

 
    public String getMaintenanceDeadline() { //Zusatzmethode
        String timeString = "";
        double cost = calculateMaintenanceCost();
        
     
        if (cost < 600) {
            timeString = "5 Tage";
        } else if (cost > 1200) {
            timeString = "3 Tage"; 
        } else {
            timeString = "1 Tag";
        }
        return String.format("Du hast noch %s Zeit um die Wartung abzuschließen", timeString);
    }

    
    @Override
    public boolean needsMaintenance() {
        return this.getOperatingHours() > 800 || this.getSafetyLevel() >= 4 || this.criticalSystem;
    }

    
    @Override
    public double calculateMaintenanceCost() {
        double cost = 500 + this.getOperatingHours() * 0.8;
        if (this.criticalSystem) {
            cost += 1000;
        }
        return cost;
    }

    
    @Override
    public String toString() {
        return super.toString() + "\nUnterstützte Ressource: " + supportedResource + 
               "\nKritisches System: " + (criticalSystem ? "Ja" : "Nein") + 
               "\n" + getMaintenanceDeadline();
    }
    public boolean dieIfCostToHigh() {  //Zusatzmethode
    	return calculateMaintenanceCost() > 10000; //Wenn kosten zu Teuer alles Sprengen
    }
}