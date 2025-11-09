public class Appointment {
    private final String patientName;
    private final String patientPhone;
    private final String preferredTime;
    private final HealthProfessional doctor;
    
    public Appointment() {
        this.patientName = "Unknown";
        this.patientPhone = "Unknown";
        this.preferredTime = "Unknown";
        this.doctor = null;
    }
    
    public Appointment(String patientName, String patientPhone, String preferredTime, HealthProfessional doctor) {
        this.patientName = patientName;
        this.patientPhone = patientPhone;
        this.preferredTime = preferredTime;
        this.doctor = doctor;
    }
    
    public void printAppointmentDetails() {
        System.out.println("预约详情:");
        System.out.println("患者姓名: " + patientName);
        System.out.println("患者手机: " + patientPhone);
        System.out.println("预约时间: " + preferredTime);
        System.out.println("医生: " + doctor.getName());
        System.out.println("医生ID: " + doctor.getID());
        System.out.println("医生专业: " + doctor.getSpecialization());
        System.out.println("------------------------");
    }
    
    public String getPatientName() { 
        return patientName; 
    }
    
    public String getPatientPhone() { 
        return patientPhone; 
    }
    
    public String getPreferredTime() { 
        return preferredTime; 
    }
    
    public HealthProfessional getDoctor() { 
        return doctor; 
    }
}