package com.course;

import java.io.*;

class CourseService {
	Course courses[] = new Course[10];
	int count = 0;
	
	void addCourse(Course c) {
		courses[count] = c;
		count++;
	try {
		BufferedWriter bw = new BufferedWriter(new FileWriter("courses.txt", true));
		bw.write(c.getCourseId() + " " + c.getCourseName() + " " + c.getMaxSeats());
		bw.newLine();
		bw.close();
	} catch (Exception e) {
		System.out.println("File error");
		}
	}

	void enrollStudent(long courseId, Student s) throws CourseFull, CourseNotFound {
	Course found = null;
	for(int i = 0; i < count; i++) {
		if(courses[i].getCourseId() == courseId) {
			found = courses[i];
		}
	}
	if(found == null) { throw new CourseNotFound("Course Not Found");
}

	if(found.getEnrolledStudents() >= found.getMaxSeats()) {
		throw new CourseFull("Course Full");
	}
	found.increaseStudents();
	System.out.println("Student " + s.getStudentName() + " enrolled in " + found.getCourseName());
	}
	
	void viewCourses() {
		for(int i = 0; i < count; i++) {
			courses[i].display();
		}
	}
}