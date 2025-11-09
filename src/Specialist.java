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
        System.out.println("医疗专业人员详细信息是：");
        System.out.println("类型: 专科医生");
        super.printDetails();
        System.out.println("专科领域: " + specialtyArea);
        System.out.println("------------------------");
    }
    
    public String getSpecialtyArea() { 
        return specialtyArea; 
    }
}