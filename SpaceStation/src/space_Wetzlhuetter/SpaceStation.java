package space_Wetzlhuetter;

import java.util.ArrayList;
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
        for (SpaceEquipment eq : equipmentList) {
            if (eq.needsMaintenance()) {
                System.out.println(eq);
            }
        }
    }
	public void printSortedByMaintenanceCost() {
        System.out.println("--- Geräte sortiert nach Wartungskosten ---");
        ArrayList<SpaceEquipment> maintainables = new ArrayList<>();
        for (SpaceEquipment eq : equipmentList) {
        	//ALle die 0 sind weg und dadurch auch die EInwegsachen
            if (eq.calculateMaintenanceCost() > 0) {
                maintainables.add(eq);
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
}
