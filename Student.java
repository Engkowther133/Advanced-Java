package Advanced_Lab.java;

import java.util.ArrayList;

class Student {

    private String studentId;
    private String name;
    private ArrayList<Course> enrolledCourses;

    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        enrolledCourses = new ArrayList<>();
    }

    public void enroll(Course course) {
        enrolledCourses.add(course);
        System.out.println(name + " enrolled in " + course.getTitle());
    }

    public void viewCourses() {
        System.out.println("Courses for " + name);
        for (Course c : enrolledCourses) {
            System.out.println(c.getTitle());
        }
    }
}
