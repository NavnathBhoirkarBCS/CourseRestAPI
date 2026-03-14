package com.example.CourseRestAPI.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.CourseRestAPI.bean.Course;
import com.example.CourseRestAPI.repository.CourseRepository;

@Service
public class CourseServiceImpl implements CourseService {

	@Autowired
	private CourseRepository courseRepository;
	
	@Override
	public Course addCourse(Course course) {
		// TODO Auto-generated method stub
		Course fresh_course= courseRepository.save(course);
		return fresh_course;
	}

	@Override
	public List<Course> fetchAllCourses() {
		// TODO Auto-generated method stub
		List<Course> courses=courseRepository.findAll();
		return courses;
	}

	@Override
	public Course modifiedCourse(int id,Course course) {
		// TODO Auto-generated method stub
		Course updatedCourse=courseRepository.findById(id).orElseThrow(()->new RuntimeException("Course Not Found"));
		updatedCourse.setCourseFee(course.getCourseFee());
		updatedCourse.setCourseName(course.getCourseName());
		Course courseUpdated=courseRepository.save(updatedCourse);
		return courseUpdated;
	}

	@Override
	public Course findByCourseId(int id) {
		// TODO Auto-generated method stub
		return courseRepository.findById(id).orElseThrow(()->new RuntimeException("Course Not Found"));
	}

	@Override
	public List<Course> removeCourse(int id) {
		// TODO Auto-generated method stub
		courseRepository.deleteById(id);
		return courseRepository.findAll();	
	}

	  public String getServiceType() {
	        return "Default Service";
	    }
}
