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
        System.out.println("医疗专业人员详细信息是：");
        System.out.println("类型: 全科医生");
        super.printDetails();
        System.out.println("可以开处方: " + (canPrescribeMedication ? "是" : "否"));
        System.out.println("------------------------");
    }
    
    public boolean canPrescribeMedication() { 
        return canPrescribeMedication; 
    }
}