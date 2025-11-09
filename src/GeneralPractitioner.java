public class GeneralPractitioner extends HealthProfessional {
    private final boolean canPrescribeMedication;
    
    public GeneralPractitioner() {
        super();
        this.canPrescribeMedication = true;
    }
    
    public GeneralPractitioner(int ID, String name, String specialization, boolean canPrescribeMedication) {
        super(ID, name, specialization);
        this.canPrescribeMedication = canPrescribeMedication;
    }
    
    public void printProfessionalDetails() {
        System.out.println("Details of medical professionals are：");
        System.out.println("Type: General Practitioner");
        super.printDetails();
        System.out.println("Can prescribe: " + (canPrescribeMedication ? "yes" : "no"));
        System.out.println("------------------------");
    }
    
    public boolean canPrescribeMedication() { 
        return canPrescribeMedication; 
    }
}