package com.course;
import com.course.students;
import com.course.exceptions;
import com.course.service;
public class mains {

    public static void main(String[] args) {

        CourseService service = new CourseService();

        try {
            Course c1 = new Course(1, "Engineering", 2);
            Course c2 = new Course(2, "Commerrece", 3);
            Course c3 = new Course(3, "Medical", 3);

            service.addCourse(c1);
            service.addCourse(c2);
            service.addCourse(c3);


            Student s1 = new Student(1, "Neuvillate");
            Student s2 = new Student(2, "Furina");
            Student s3 = new Student(3, "Navia");
            Student s4 = new Student(4, "Diluc");
            Student s5 = new Student(5, "Kazuha");
            Student s6 = new Student(6, "Jean");
            Student s7 = new Student(7, "Varka");
            Student s8 = new Student(8, "Raiden");
            Student s9 = new Student(9, "Flins");
            Student s10 = new Student(10, "Xilonen");

            service.enrollStudent(1, s1);
            service.enrollStudent(2, s2);
            service.enrollStudent(3, s3);
            service.enrollStudent(2, s4);
            service.enrollStudent(3, s5);
            service.enrollStudent(2, s6);
            service.enrollStudent(1, s7);
            service.enrollStudent(2, s8);
            service.enrollStudent(2, s9);
            service.enrollStudent(3, s10);

            service.viewCourses();

        } catch (CourseFull e) {
            System.out.println(e.getMessage());
        } catch (CourseNotFound e) {
            System.out.println(e.getMessage());
        } catch (Exception e){
	    System.out.println(e.getMessage());
	} 
    }
}