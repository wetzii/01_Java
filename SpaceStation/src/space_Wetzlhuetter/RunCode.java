package space_Wetzlhuetter;

public class RunCode {
    
    //Static das für ganze Klasse gilt
    static SpaceStation station = new SpaceStation("Hlidskjalf");

    public static void main(String[] args) {
     System.out.println("Starte Test");
        
       //JEde Methode
        initializeTestDevices();
        executeDisplayTests();
        executeSearchTest();
        executeInteractionTest();
        executeMaintenanceTests();
        executeCleanupTest();

        System.out.println("===========================================");
        System.out.println("ALLE METHODENTESTS BEENDET");
        System.out.println("==========================================");
    }

    private static void initializeTestDevices() {
    	//KI-Ab hier
    	ResearchDevice res1 = new ResearchDevice("Gamma Spectrometer", "Alex", 3, 1100, "Nuclear Physics", 12.5, "30.08.2026");
        ResearchDevice res2 = new ResearchDevice("Exoplanet Tracker", "Pachatz", 5, 150, "Astrobiology", 24.0, "15.09.2026");
        LifeSupportDevice life1 = new LifeSupportDevice("Oxygen Core", "Matthi", 5, 950, "Oxygen", true);
        LifeSupportDevice life2 = new LifeSupportDevice("Water Purifier", "Schneider", 3, 200, "Water", false);
        DisposableDevice disp1 = new DisposableDevice("Emergency Valve", "Masoong", 1, 0, "Pressure Relief", false);
        //KI-STOP
        station.addEquipment(res1);
        station.addEquipment(res2);
        station.addEquipment(life1);
        station.addEquipment(life2);
        station.addEquipment(disp1);
    }

    // Testfür Liste u Sotieren
    private static void executeDisplayTests() {
        station.printAllEquipment();
        station.printSortedEquipment();
    }

    // ID-Suche testen
    private static void executeSearchTest() {
        System.out.println("\nStarte Test zum suchen");
        SpaceEquipment found = station.findByEquipmentId(667);
        if (found != null) {
            System.out.println("Gefunden über Methode: " + found.getNameString());
            }
    }

    // SCHRITT 4: Gerätezustände verändern
    private static void executeInteractionTest() {
        System.out.println("Starte Einwegtest...");
        SpaceEquipment device = station.findByEquipmentId(671); // ID der Emergency Valve
        
        if (device instanceof DisposableDevice) {
            DisposableDevice disp = (DisposableDevice) device;
            disp.useDevice(); // Benutzt das Einwegteil
        }
    }

    //Berechnungen und Services testen
    private static void executeMaintenanceTests() {
        station.printMaintenanceRequired();
        station.printSortedByMaintenanceCost();
    }

    //Löschfunktionen testen
    private static void executeCleanupTest() {
        System.out.println("Starte LÖschen ab Sicherheitslevel 3");
        station.removeEquipmentBelowSafetyLevel(3);
        
        // Endergebnis drucken
        station.printAllEquipment();
    }
}