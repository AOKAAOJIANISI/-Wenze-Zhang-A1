public class Specialist extends HealthProfessional {
    private final String specialtyArea;
    
    public Specialist() {
        super();
        this.specialtyArea = "Unknown Specialty";
    }
    
    public Specialist(int ID, String name, String specialization, String specialtyArea) {
        super(ID, name, specialization);
        this.specialtyArea = specialtyArea;
    }
    
    public void printProfessionalDetails() {
        System.out.println("Details of medical professionals are：");
        System.out.println("Type: Specialist");
        super.printDetails();
        System.out.println("Specialist field: " + specialtyArea);
        System.out.println("------------------------");
    }
    
    public String getSpecialtyArea() { 
        return specialtyArea; 
    }
}