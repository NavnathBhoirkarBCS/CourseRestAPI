package com.example.CourseRestAPI.service;

import java.util.List;

import com.example.CourseRestAPI.bean.Course;

public interface CourseService {
	public Course addCourse(Course course);
	public Course findByCourseId(int id);
    public List<Course> fetchAllCourses();
    public Course modifiedCourse(int id,Course course);
    public List<Course> removeCourse(int id);
}
