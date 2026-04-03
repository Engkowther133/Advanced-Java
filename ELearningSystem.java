package Advanced_Lab.java;

public class ELearningSystem {

    public static void main(String[] args) {

        try {

            // 4 Courses
            Course c1 = new OnlineCourse(
                    "C123060","Java Programming",25,10,"Zoom");

            Course c2 = new OfflineCourse(
                    "C123061","Database Systems",15,20,"Mogadishu",50);

            Course c3 = new OnlineCourse(
                    "C123062","Web Development",30,12,"Zoom");

            Course c4 = new OfflineCourse(
                    "C123063","Networking",20,18,"Hargeisa",40);

            // 4 Students
            Student s1 = new Student("S1","Kowthar");
            Student s2 = new Student("S2","Mohamed");
            Student s3 = new Student("S3","Samiira");
            Student s4 = new Student("S4","Sihaam");

            // Enroll
            s1.enroll(c1);
            s2.enroll(c2);
            s3.enroll(c3);
            s4.enroll(c4);

            // Interface calls
            ((Enroll)c1).enrollStudent("Kowthar");
            ((Enroll)c2).enrollStudent("Mohamed","mohamed@gmail.com");
            ((Enroll)c3).enrollStudent("Samiira");
            ((Enroll)c4).enrollStudent("Sihaam","sihaam@gmail.com");

            ((Trackable)c1).trackProgress("Kowthar",90);
            ((Trackable)c3).trackProgress("Samiira",85);

            ((Schedulable)c2).scheduleClass("10-Apr-2026","8:00 AM");
            ((Schedulable)c4).scheduleClass("12-Apr-2026","10:00 AM");

            ((Certifiable)c2).issueCertificate("Mohamed");
            ((Certifiable)c4).issueCertificate("Sihaam");

            // Display courses
            c1.displayCourseDetails();
            System.out.println("Fee: " + c1.calculateFee());

            c2.displayCourseDetails();
            System.out.println("Fee: " + c2.calculateFee());

            c3.displayCourseDetails();
            System.out.println("Fee: " + c3.calculateFee());

            c4.displayCourseDetails();
            System.out.println("Fee: " + c4.calculateFee());

            // View courses
            s1.viewCourses();
            s2.viewCourses();
            s3.viewCourses();
            s4.viewCourses();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}