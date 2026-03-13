package com.course;

class CourseFull extends Exception {
    CourseFull(String msg) {
        super(msg);
    }
}

class CourseNotFound extends Exception {
    CourseNotFound(String msg) {
        super(msg);
    }
}