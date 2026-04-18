package com.jpsider.manytomany.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Courses {
	
	@Id
	private int courseId;
	private String cName;
	private int duration;
	private int fees;
	
	
	public int getCourseId() {
		return courseId;
	}
	public void setCourseId(int courseId) {
		this.courseId = courseId;
	}
	public String getcName() {
		return cName;
	}
	public void setcName(String cName) {
		this.cName = cName;
	}
	public int getDuration() {
		return duration;
	}
	public void setDuration(int duration) {
		this.duration = duration;
	}
	public int getFees() {
		return fees;
	}
	public void setFees(int fees) {
		this.fees = fees;
	}
	

}
