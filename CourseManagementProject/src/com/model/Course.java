package com.model;

public class Course {
	private int cid;
	private String cname;
	
	
	public int getCid() {
		return cid;
	}
	public void setCid(int cid) {
		this.cid = cid;
	}
	public String getCname() {
		return cname;
	}
	public void setCname(String cname) {
		this.cname = cname;
	}
	@Override
	public String toString() {
		return "| " + cid + "\t\t | " + cname + "\t\t";
	}
	
	
	
//	@Override
//	public String toString() {
//		return "Course Details: \n"
//				+ "---------------------------------\n"
//				+ "| CourseId\t | CourseName\t|\n" 
//				+ "| "+cid +"\t\t |"+" "+cname +"\t\t|\n" 
//				+ "---------------------------------";
//	}
	
	

}
