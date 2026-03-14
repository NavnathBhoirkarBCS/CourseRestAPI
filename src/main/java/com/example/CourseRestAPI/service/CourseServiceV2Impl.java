package com.example.CourseRestAPI.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.CourseRestAPI.bean.Course;

@Service
public class CourseServiceV2Impl implements CourseService {
	 public String getServiceType() {
	        return "Advanced Service";
	    }

	 @Override
	 public Course addCourse(Course course) {
		// TODO Auto-generated method stub
		return null;
	 }

	 @Override
	 public Course findByCourseId(int id) {
		// TODO Auto-generated method stub
		return null;
	 }

	 @Override
	 public List<Course> fetchAllCourses() {
		// TODO Auto-generated method stub
		return null;
	 }

	 @Override
	 public Course modifiedCourse(int id, Course course) {
		// TODO Auto-generated method stub
		return null;
	 }

	 @Override
	 public List<Course> removeCourse(int id) {
		// TODO Auto-generated method stub
		return null;
	 }
}
