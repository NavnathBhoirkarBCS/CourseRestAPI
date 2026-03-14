package com.example.CourseRestAPI.bean;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="course")
public class Course {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name ="course_id")
   private int id;
	@Column(name="course-name")
   private String courseName;
	@Column(name="course-fee")
   private double courseFee;
   
	
	/*
	 * public Course(int id,String courseName,double courseFee){ this.id=id;
	 * this.courseName=courseName; this.courseFee=courseFee; } public Course() {
	 * 
	 * }
	 */
   
   public void setId(int id) {
	   this.id=id;
   }
   public int getId() {
	   return this.id;
   }
   public void setCourseName(String courseName) {
	   this.courseName=courseName;
   }
   public String getCourseName() {
	   return this.courseName;
   }
   
   public void setCourseFee(double courseFee) {
	   this.courseFee=courseFee;
   }
   public double getCourseFee() {
	  return this.courseFee;
   }

   @Override
   public int hashCode() {
	return Objects.hash(id);
   }

   @Override
   public boolean equals(Object obj) {
	if (this == obj)
		return true;
	if (obj == null)
		return false;
	if (getClass() != obj.getClass())
		return false;
	Course other = (Course) obj;
	return id == other.id;
   }
   
}
