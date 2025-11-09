import java.util.ArrayList;

public class AssignmentOne {
    
    public static void main(String[] args) {

        GeneralPractitioner gp1 = new GeneralPractitioner(101, "Doctor Zhang", "General practice", true);
        GeneralPractitioner gp2 = new GeneralPractitioner(102, "Doctor Li", "Family Medicine", true);
        GeneralPractitioner gp3 = new GeneralPractitioner(103, "Doctor Wang", "Primary healthcare", true);
        
        Specialist specialist1 = new Specialist(201, "Doctor Liu", "Cardiology", "Cardiac Surgery");
        Specialist specialist2 = new Specialist(202, "Doctor Chen", "Radiology", "Medical imaging");
        
        System.out.println("\nGeneral Practitioner Information:");
        gp1.printProfessionalDetails();
        gp2.printProfessionalDetails();
        gp3.printProfessionalDetails();
        
        System.out.println("Specialist doctor information:");
        specialist1.printProfessionalDetails();
        specialist2.printProfessionalDetails();
        
        System.out.println("------------------------------");
        

        ArrayList<Appointment> appointments = new ArrayList<>();
        

        createAppointment(appointments, "Zhang San", "13800138001", "09:00", gp1);
        createAppointment(appointments, "Li Si", "13800138002", "10:30", gp2);
        
   
        HealthProfessional doc1 = specialist1;
        HealthProfessional doc2 = specialist2;
        createAppointment(appointments, "Wang Wu", "13800138003", "14:00", doc1);
        createAppointment(appointments, "Zhao Liu", "13800138004", "15:30", doc2);
        

        printExistingAppointments(appointments);

        cancelBooking(appointments, "13800138002");
        

        printExistingAppointments(appointments);
        
        System.out.println("------------------------------");
    }
    

    public static void createAppointment(ArrayList<Appointment> appointments, 
                                       String patientName, String patientPhone, 
                                       String preferredTime, HealthProfessional doctor) {
        if (patientName != null && !patientName.trim().isEmpty() && 
            patientPhone != null && !patientPhone.trim().isEmpty() && 
            preferredTime != null && !preferredTime.trim().isEmpty() && 
            doctor != null) {
            
            Appointment newAppointment = new Appointment(patientName.trim(), patientPhone.trim(), preferredTime.trim(), doctor);
            appointments.add(newAppointment);
            System.out.println("Appointment successfully created: " + patientName + " - " + preferredTime);
        } else {
            System.out.println("Error: Unable to create appointment, missing required information");
        }
    }
    

    public static void printExistingAppointments(ArrayList<Appointment> appointments) {
        if (appointments.isEmpty()) {
            System.out.println("There are currently no appointment records");
        } else {
            System.out.println("\nExisting appointment records:");
            for (int i = 0; i < appointments.size(); i++) {
                System.out.println("Appointment " + (i + 1) + ":");
                appointments.get(i).printAppointmentDetails();
            }
        }
    }
    

    public static void cancelBooking(ArrayList<Appointment> appointments, String phoneNumber) {
        boolean found = false;
        for (int i = 0; i < appointments.size(); i++) {
            if (appointments.get(i).getPatientPhone().equals(phoneNumber)) {
                System.out.println("Cancel the appointment: " + appointments.get(i).getPatientName());
                appointments.remove(i);
                found = true;
                break;
            }
        }
        
        if (!found) {
            System.out.println("Error: Mobile number not found " + phoneNumber + " Appointment");
        }
    }
}