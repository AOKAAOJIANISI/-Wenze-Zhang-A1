public class HealthProfessional {
    private final int ID;
    private final String name;
    private final String specialization;
    
    public HealthProfessional() {
        this.ID = 0;
        this.name = "Unknown";
        this.specialization = "General";
    }
    
    public HealthProfessional(int ID, String name, String specialization) {
        this.ID = ID;
        this.name = name;
        this.specialization = specialization;
    }
    
    public void printDetails() {
        System.out.println("ID: " + ID);
        System.out.println("Name: " + name);
        System.out.println("Specialization: " + specialization);
    }
    
    public int getID() { 
        return ID; 
    }
    
    public String getName() { 
        return name; 
    }
    
    public String getSpecialization() { 
        return specialization; 
    }
}