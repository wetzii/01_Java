package space_Wetzlhuetter;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.TreeSet;
import java.util.Iterator;

public class SpaceStation {
	
	private String name;
	private ArrayList<SpaceEquipment> equipmentList = new ArrayList<>();
	private TreeSet<SpaceEquipment> sortedEquipment = new TreeSet<>();
	private HashMap<Integer, SpaceEquipment> equipmentMap = new HashMap<>();
	
	public SpaceStation(String name){
		this.name = name;
	}
	public String getName() {
		return name;
	}
	private double getMaintenanceCost(SpaceEquipment s) {
		return((Maintable) s).calculateMaintenanceCost();
	}
	public void addEquipment(SpaceEquipment s) {
		equipmentList.add(s);
		sortedEquipment.add(s);
		equipmentMap.put(s.getPersonalID(), s);
	}
	public void printAllEquipment() {
		for(SpaceEquipment s: equipmentList) {
			System.out.println(equipmentList);
		}
	}
	public void printSortedEquipment() {
		for(SpaceEquipment s: sortedEquipment) {
			System.out.println(s);
		}
	}
	public SpaceEquipment findByEquipmentId(int id) {
		return equipmentMap.get(id); //Müsste im Normalfall eh Null zurückgeben wenn nicht gefunden --> Exception hätte auch gut Gepasst
	}
	public void removeEquipmentBelowSafetyLevel(int minSafeLevel) {
		 System.out.println("--- LÖschen nach Sicherheitslevel ---");
	
		 
		Iterator<SpaceEquipment> iterator = equipmentList.iterator(); //Iterator für Liste
		
        while (iterator.hasNext()) {
            SpaceEquipment eq = iterator.next();
            
            if (eq.getSafetyLevel() < minSafeLevel) {
                equipmentMap.remove(eq.getPersonalID());  //Removen über ID von Map
                sortedEquipment.remove(eq); //Remove mit Objekt von Set
                iterator.remove();	//Über Iterator aus Liste entfernen 
            }
        }
    }
	public void printMaintenanceRequired() {
        System.out.println("--- Wartung dringend erforderlich ---");
       for(SpaceEquipment e: equipmentList) {
    	   if(e instanceof Maintable&& ((Maintable) e).needsMaintenance()) {
    		   System.out.println(e);
    	   }
       }
	}
	public void printByEngineer(Engineer engineer) {
        System.out.println("--- Geräte für Engineer: " + engineer.getName() + " ---");
        for (SpaceEquipment eq : equipmentList) {
            if (eq.getReposibleEngineer() != null && eq.getReposibleEngineer().equals(engineer)) {
                System.out.println(eq);
            }
        }
    }
	public void printByMaintenanceCost() {
		ArrayList<SpaceEquipment> maintanableEquipment = new ArrayList<SpaceEquipment>();
		
		for(SpaceEquipment s: equipmentList) {
			if(s instanceof Maintable) {
				maintanableEquipment.add(s);
			}
		}
		
		maintanableEquipment.sort(
			    Comparator
			        .comparingDouble(this::getMaintenanceCost)
			        .reversed()
			        .thenComparing(SpaceEquipment::getNameString)
			);
		for(SpaceEquipment s: maintanableEquipment) {
			System.out.println(s);
		}
	}
}
