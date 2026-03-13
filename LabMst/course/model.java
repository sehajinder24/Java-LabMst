package com.course;

class Course {
	private long courseId;
	private String courseName;
	private int maxSeats;
	private int enrolledStudents;

	Course(long courseId, String courseName, int maxSeats) {
		this.courseId = courseId;
		this.courseName = courseName;
		this.maxSeats = maxSeats;
		this.enrolledStudents = 0;
	}

	long getCourseId() {
		return courseId;
	}

	String getCourseName() {
		return courseName;
	}

	int getMaxSeats() {
		return maxSeats;
	}

	int getEnrolledStudents() {
		return enrolledStudents;
	}
	
	void increaseStudents() {
		enrolledStudents++;
	}
	void display() {
		System.out.println(courseId + " " + courseName + " " + maxSeats + " " + enrolledStudents + " \n");
	}
}


class Student {

	private long studentId;
	private String studentName;

	Student(long studentId, String studentName) {
		this.studentId = studentId;
		this.studentName = studentName;
	}

	long getStudentId() {
		return studentId;
	}

	String getStudentName() {
		return studentName;
	}
}