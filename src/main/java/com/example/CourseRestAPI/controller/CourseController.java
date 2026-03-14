package com.example.CourseRestAPI.controller;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.CourseRestAPI.bean.Course;
import com.example.CourseRestAPI.service.CourseService;

@RestController
public class CourseController {

	@Autowired
	@Qualifier("courseServiceImpl")
	private CourseService courseService;


//	@PostMapping(value="/course", produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
	@PostMapping(value="/course")
	public ResponseEntity<Course> addCourses(@RequestBody Course course)
	{ 
		/*
		 * Set<Course> courses= new HashSet<Course>(); courses.add(new
		 * Course(1,"Java Backend",50000.0));
		   courses.add(course);
		   
		   */
		return ResponseEntity.ok(courseService.addCourse(course));
   }
	
	@GetMapping(value="/course/{id}")
	public ResponseEntity<Course> fetchCourse(@PathVariable int id){
		return ResponseEntity.ok(courseService.findByCourseId(id));
	}
	
	@GetMapping("/course")
	public ResponseEntity<List<Course>> fetchCourse(){
		return ResponseEntity.ok(courseService.fetchAllCourses());
	}
	
	@PutMapping("/course/{id}")
	public ResponseEntity<Course> modifyCourse(@PathVariable int id,@RequestBody Course course ){
		return ResponseEntity.ok(courseService.modifiedCourse(id, course));
	}
	@DeleteMapping("/course/{id}")
	public ResponseEntity<List<Course>> removeCourse(@PathVariable int id){
		return ResponseEntity.ok(courseService.removeCourse(id));
	}
}
