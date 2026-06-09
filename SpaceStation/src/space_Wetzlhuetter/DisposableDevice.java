package space_Wetzlhuetter;

public class DisposableDevice extends SpaceEquipment {
    
    private String usagePurpose;
    private boolean alreadyUsed;

    // Konstruktor (passend zu deiner Struktur)
    public DisposableDevice(String nameString, String responsibleEngineer, int safetyLevel, int operatingHours,
                            String usagePurpose, boolean alreadyUsed) {
        super(nameString, responsibleEngineer, safetyLevel, operatingHours);
        this.usagePurpose = usagePurpose;
        this.alreadyUsed = alreadyUsed;
    }

    // Getter
    public String getUsagePurpose() {
        return usagePurpose;
    }

    public boolean isAlreadyUsed() {
        return alreadyUsed;
    }

    // Da Einweggeräte keine Wartung haben, gibt diese Methode eine passende Nachricht zurück
    public String getMaintenanceDeadline() {
        return "Dieses Gerät ist ein Einwegartikel. Es wird nach Gebrauch ersetzt und nicht gewartet!";
    }

    // Einweggeräte müssen laut Angabe nicht gewartet werden, daher immer false
    @Override
    public boolean needsMaintenance() {
        return false;
    }

    // Einweggeräte verursachen keine Wartungskosten, daher immer 0.0
    @Override
    public double calculateMaintenanceCost() {
        return 0.0;
    }

 
    public void useDevice() { //ZUsatz-Methode
        if (!alreadyUsed) {
            this.alreadyUsed = true;
            System.out.println(this.getNameString() + " wurde erfolgreich für folgenden Zweck eingesetzt: " + usagePurpose);
        } else {
            System.out.println("WARNUNG: " + this.getNameString() + " ist bereits verbraucht und kann nicht mehr benutzt werden!!!");
        }
    }

 
    public boolean needsRecycling() {   //2. Zusatz - Methode
        // Wenn benützt und niedriges Sciherheitslevel
        return this.alreadyUsed && this.getSafetyLevel() < 3;
    }
    
    @Override
    public String toString() {
        return super.toString() + "\nVerwendungszweck: " + usagePurpose + 
               "\nBereits verbraucht: " + (alreadyUsed ? "Ja" : "Nein") + //Kurzversion
               "\n" + getMaintenanceDeadline();
    }
}