package space_Wetzlhuetter;

import java.util.Objects;

public class Engineer {
    private String name;
    private String specialization;
    private int experienceYears;
    private int employeeLevel;

    public Engineer(String name, String specialization, int experienceYears) {
        this.name = name;
        this.specialization = specialization;
        this.experienceYears = experienceYears;
        this.employeeLevel = 1;
    }

  
    public boolean isSenior() {
        return this.experienceYears >= 5;
    }

    public void promote(String newSpecialization) {
        this.experienceYears++;
        this.specialization = newSpecialization;
    }

    // Getter
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
    public int getExperienceYears() { return experienceYears; }

    @Override
    public boolean equals(Object o) {
     if(this == o)return true;
     if(o == null) return false;
     if(o.getClass() != this.getClass()) return false;
     
     Engineer other = (Engineer) o;
     
     return this.getName().equals(other.getName()) && this.getSpecialization().equals(other.getSpecialization());
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, getSpecialization());
    }
    public void increaseEmployeeLevel() {
    	employeeLevel ++;
    }
    public void printEmployeeLevel() {
    	System.out.println("Der Mitarbeiter ist auf Hirachielevel: " + employeeLevel);
    }
}