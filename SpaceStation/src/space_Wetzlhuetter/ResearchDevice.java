package space_Wetzlhuetter;



public class ResearchDevice extends SpaceEquipment implements Maintable{
	
	private String researchField;
    private double dataOutputPerHour;
  
    
    public ResearchDevice(String nameString, String reposibleEngineer, int safetyLevel, int operatingHours,
			String researchField, double dataOutputPerHour, String maintenanceDeadline) {
		super(nameString, reposibleEngineer, safetyLevel, operatingHours);
	
		this.researchField = researchField;
		this.dataOutputPerHour = dataOutputPerHour;
	}
    
    public String getResearchField() {
		return researchField;
	}

	public double getDataOutputPerHour() {
		return dataOutputPerHour;
	}

	public String getMaintenanceDeadline() { //1.Zusatzmethode
		String timeString = "";
		if(calculateMaintenanceCost() < 300) {
			timeString = "90 Tage";
		} else if(calculateMaintenanceCost() > 900) {
			timeString ="30 Tage";
		}else {
			timeString ="5 Tage";
		}
		return String.format("Du hast noch %s Zeit um die Wartung abzuschließen",timeString);
	}

	@Override
    public boolean needsMaintenance() {
    	return this.getOperatingHours() > 1000 || this.getSafetyLevel() >= 4 || dataOutputPerHour > 15;
    }
    @Override
    public double calculateMaintenanceCost() {
    	return 200 + this.getOperatingHours() * 0.4 + dataOutputPerHour * 10;
    }

	@Override
	public String toString() {
		return super.toString() + "\nForschungsfeld: " + researchField + "\nDatenausgabe pro h" + dataOutputPerHour
				+ "\nZeit für die Wartung";
	}
	public String resarchResult() { //2. Zusatz-Methode
		int i =(int) (Math.random()) * 10;
				// Ein String-Array mit 10 wissenschaftlichen Forschungsfeldern / Formeln
				String[] researchTopics = new String[10];
				//Befüllt von KI
				researchTopics[0] = "CO2 Spectroscopy";        // Kohlendioxid-Spektroskopie
				researchTopics[1] = "H2O Ice Detection";       // Wassereis-Erkennung (z.B. auf Monden)
				researchTopics[2] = "O3 Layer Analysis";       // Ozonschicht-Analyse
				researchTopics[3] = "CH4 Methane Tracking";    // Methangas-Verfolgung
				researchTopics[4] = "NH3 Ammonia Synthesis";   // Ammoniak-Synthese in Schwerelosigkeit
				researchTopics[5] = "He3 Fusion Research";     // Helium-3 Kernfusions-Forschung
				researchTopics[6] = "Fe2O3 Regolith Study";    // Eisenoxid-Untersuchung im Marsboden
				researchTopics[7] = "N2 Liquid Behavior";      // Verhalten von flüssigem Stickstoff
				researchTopics[8] = "CO Carbon Monoxide Flux"; // Kohlenmonoxid-Strömungsmessung
				researchTopics[9] = "H2 Hydrogen Fuel Cells";  // Wasserstoff-Brennstoffzellen im All;
				
				return researchTopics[i];
	}
    
}
