package com.model;

public class Faculty {
	private int fid;
	private String fname;
	
	private Course course;

	public int getFid() {
		return fid;
	}

	public void setFid(int fid) {
		this.fid = fid;
	}

	public String getFname() {
		return fname;
	}

	public void setFname(String fname) {
		this.fname = fname;
	}

	public Course getCourse() {
		return course;
	}

	public void setCourse(Course course) {
		this.course = course;
	}

	@Override
	public String toString() {
		return
//		"Faculty Details: \n"
//		+ "----------------------------------------------------------------\n"
//	    + "FacultyId\t | FacultyName\t | CourseId\t | CourseName\t|\n" 
	     "| "+fid +"\t\t |"+" "+fname +" \t"+ course+"\t" ;
//	    + "----------------------------------------------------------------";
//		return "Faculty [fid=" + fid + ", fname=" + fname + ", course=" + course + "]";
	}
	
	

}
