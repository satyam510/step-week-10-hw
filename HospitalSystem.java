class Admin {
    public void manageAppointments() {
        System.out.println("Admin manages appointments");
    }
}

class Doctor {
    public void updateRecords() {
        System.out.println("Doctor updates patient records");
    }
}

class Patient {
    public void generateBill() {
        System.out.println("Patient generates bill");
    }
}

public class HospitalSystem {
    public static void main(String[] args) {
        Admin admin = new Admin();
        Doctor doctor = new Doctor();
        Patient patient = new Patient();

        admin.manageAppointments();
        doctor.updateRecords();
        patient.generateBill();
    }
}
