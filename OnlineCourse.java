package Advanced_Lab.java;

import java.util.ArrayList;

class OnlineCourse extends Course implements Enroll, Trackable {

    private String platform;
    private ArrayList<String> students = new ArrayList<>();

    public OnlineCourse(String id, String title, int duration,
                        double baseFee, String platform) {
        super(id, title, duration, baseFee);
        this.platform = platform;
    }

    public double calculateFee() {
        double fee = getBaseFee() * getDuration() * 0.7;

        if (getDuration() > 20) {
            fee = fee * 0.9;
        }
        return fee;
    }

    public void enrollStudent(String name) {
        students.add(name);
        System.out.println(name + " enrolled in Online Course");
    }

    public void enrollStudent(String name, String email) {
        students.add(name);
        System.out.println(name + " enrolled with email " + email);
    }

    public void trackProgress(String studentName, int progressPercentage) {
        System.out.println(studentName + " progress: " + progressPercentage + "%");
    }
}
