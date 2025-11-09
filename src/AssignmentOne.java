import java.util.ArrayList;

public class AssignmentOne {
    
    public static void main(String[] args) {
        // 第三部分 - 使用类和对象
        System.out.println("第三部分 - 使用类和对象");
        
        // 创建三个全科医生对象
        GeneralPractitioner gp1 = new GeneralPractitioner(101, "张医生", "全科医疗", true);
        GeneralPractitioner gp2 = new GeneralPractitioner(102, "李医生", "家庭医学", true);
        GeneralPractitioner gp3 = new GeneralPractitioner(103, "王医生", "初级保健", true);
        
        // 创建两个其他类型医疗专业人员对象
        Specialist specialist1 = new Specialist(201, "刘医生", "心脏病学", "心脏外科");
        Specialist specialist2 = new Specialist(202, "陈医生", "放射学", "医学影像");
        
        // 打印所有健康专业人员的详细信息
        System.out.println("\n全科医生信息:");
        gp1.printProfessionalDetails();
        gp2.printProfessionalDetails();
        gp3.printProfessionalDetails();
        
        System.out.println("专科医生信息:");
        specialist1.printProfessionalDetails();
        specialist2.printProfessionalDetails();
        
        System.out.println("------------------------------");
        
        // 第5部分 - 预约收集
        System.out.println("第5部分 - 预约收集");
        
        // 声明存储Appointment对象的ArrayList
        ArrayList<Appointment> appointments = new ArrayList<>();
        
        // 与全科医生预约两次
        createAppointment(appointments, "张三", "13800138001", "09:00", gp1);
        createAppointment(appointments, "李四", "13800138002", "10:30", gp2);
        
        // 再预约其他类型的健康专业人士2次 - 使用HealthProfessional引用
        HealthProfessional doc1 = specialist1;
        HealthProfessional doc2 = specialist2;
        createAppointment(appointments, "王五", "13800138003", "14:00", doc1);
        createAppointment(appointments, "赵六", "13800138004", "15:30", doc2);
        
        // 打印现有约会
        printExistingAppointments(appointments);
        
        // 取消一个现有约会
        cancelBooking(appointments, "13800138002");
        
        // 重新打印现有预约记录
        printExistingAppointments(appointments);
        
        System.out.println("------------------------------");
    }
    
    // 创建新预约的方法
    public static void createAppointment(ArrayList<Appointment> appointments, 
                                       String patientName, String patientPhone, 
                                       String preferredTime, HealthProfessional doctor) {
        if (patientName != null && !patientName.trim().isEmpty() && 
            patientPhone != null && !patientPhone.trim().isEmpty() && 
            preferredTime != null && !preferredTime.trim().isEmpty() && 
            doctor != null) {
            
            Appointment newAppointment = new Appointment(patientName.trim(), patientPhone.trim(), preferredTime.trim(), doctor);
            appointments.add(newAppointment);
            System.out.println("成功创建预约: " + patientName + " - " + preferredTime);
        } else {
            System.out.println("错误: 无法创建预约，缺少必要信息");
        }
    }
    
    // 显示现有预约的方法
    public static void printExistingAppointments(ArrayList<Appointment> appointments) {
        if (appointments.isEmpty()) {
            System.out.println("目前没有预约记录。");
        } else {
            System.out.println("\n现有预约记录:");
            for (int i = 0; i < appointments.size(); i++) {
                System.out.println("预约 " + (i + 1) + ":");
                appointments.get(i).printAppointmentDetails();
            }
        }
    }
    
    // 通过患者手机取消预约的方法
    public static void cancelBooking(ArrayList<Appointment> appointments, String phoneNumber) {
        boolean found = false;
        for (int i = 0; i < appointments.size(); i++) {
            if (appointments.get(i).getPatientPhone().equals(phoneNumber)) {
                System.out.println("取消预约: " + appointments.get(i).getPatientName());
                appointments.remove(i);
                found = true;
                break;
            }
        }
        
        if (!found) {
            System.out.println("错误: 找不到手机号为 " + phoneNumber + " 的预约");
        }
    }
}