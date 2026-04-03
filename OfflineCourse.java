package Advanced_Lab.java;

import java.util.ArrayList;

class OfflineCourse extends Course implements Enroll, Certifiable, Schedulable {

    private String location;
    private double materialFee;
    private ArrayList<String> students = new ArrayList<>();

    public OfflineCourse(String id, String title, int duration,
                         double baseFee, String location, double materialFee) {
        super(id, title, duration, baseFee);
        this.location = location;
        this.materialFee = materialFee;
    }

    public double calculateFee() {
        return (getBaseFee() * getDuration()) + materialFee + 300;
    }

    public void enrollStudent(String name) {
        students.add(name);
        System.out.println(name + " enrolled in Offline Course");
    }

    public void enrollStudent(String name, String email) {
        students.add(name);
        System.out.println(name + " enrolled with email " + email);
    }

    public void issueCertificate(String studentName) {
        System.out.println("Certificate issued to " + studentName);
    }

    public void scheduleClass(String date, String time) {
        System.out.println("Class scheduled on " + date + " at " + time);
    }
}
