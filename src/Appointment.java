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
        System.out.println("Appointment Details:");
        System.out.println("Patient Name: " + patientName);
        System.out.println("Patient's mobile phone: " + patientPhone);
        System.out.println("Appointment time: " + preferredTime);
        System.out.println("Doctor: " + doctor.getName());
        System.out.println("Doctor ID: " + doctor.getID());
        System.out.println("Doctor's expertise: " + doctor.getSpecialization());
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