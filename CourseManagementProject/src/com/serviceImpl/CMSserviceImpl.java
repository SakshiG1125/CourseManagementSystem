package com.serviceImpl;

import java.util.Scanner;

import com.Service.CMSService;
import com.model.Batch;
import com.model.Course;
import com.model.Faculty;
import com.model.Student;

public class CMSserviceImpl implements CMSService {
	Scanner sc = new Scanner(System.in);
	Course course = new Course();
	Faculty faculty = new Faculty();
	Batch batch = new Batch();
	Student student = new Student();
	boolean isCourseAdded = false;
	boolean isFacultyAdded = false;
	boolean isBatchAdded = false;
	boolean isStudentAdded = false;

	@Override
	public void addCourse() {

		System.out.println("Enter the course Id: ");
		course.setCid(sc.nextInt());

		System.out.println("Enter the Course Name: ");
		course.setCname(sc.next());

		isCourseAdded = true;
		System.out.println("Course added!");

	}

	@Override
	public void displayCourse() {
		if (isCourseAdded) {
			System.out.println("Course Details:");
			System.out.println("---------------------------------");
			System.out.println("|CourseId\t | CourseName\t|");
			System.out.println("---------------------------------");
			System.out.println(course + "|");
			System.out.println("---------------------------------");
		} else {
			System.out.println("Add Course Id and Name.");
			addCourse();
		}
	}

	@Override
	public void addFaculty() {
		System.out.println("Enter the Faculty Id: ");
		faculty.setFid(sc.nextInt());

		System.out.println("Enter the Faculty Name: ");
		faculty.setFname(sc.next());

		isFacultyAdded = true;
		System.out.println("Faculty Added!");

	}

	@Override
	public void displayFaculty() {
		if (!isCourseAdded) {
			System.out.println("Add Course Id and Name first.");
			addCourse();
		}
		if (!isFacultyAdded) {
			System.out.println("Add Faculty Id and Name first.");
			addFaculty();
		}
		faculty.setCourse(course);
		System.out.println("Faculty Details:");
		System.out.println("------------------------------------------------------------------");
		System.out.println("|FacultyId\t | FacultyName\t | CourseId\t | CourseName\t|");
		System.out.println("------------------------------------------------------------------");
		System.out.println(faculty);
		System.out.println("------------------------------------------------------------------");
	}
//	public void displayFaculty() {
//		if(isCourseAdded) {
//		if(isFacultyAdded) {
//			faculty.setCourse(course);
//			System.out.println(faculty);
//			
//		}else {
//			System.out.println("Add faculty id and name.");
//			addFaculty();
//		}	
//	}else {
//		System.out.println("Add Course Id and Name.");
//		addCourse();	
//	}
//}

	@Override
	public void addBatch() {
		System.out.println("Enter the Batch Id: ");
		batch.setBid(sc.nextInt());

		System.out.println("Enter the Batch Name: ");
		batch.setBname(sc.next());

		isBatchAdded = true;
		System.out.println("Batch Added!");

	}

	@Override
	public void displayBatch() {
		if (!isCourseAdded) {
			System.out.println("Add Course Id and Name first.");
			addCourse();
		}
		if (!isFacultyAdded) {
			System.out.println("Add Faculty Id and Name first.");
			addFaculty();
		}
		if (!isBatchAdded) {
			System.out.println("Add Batch Id and Name first.");
			addBatch();
		}
		batch.setFaculty(faculty);
		System.out.println("-------------------------------------------------------------------------------");
		System.out.println("|BatchId | BatchName | FacultyId | FacultyName\t| CourseId \t | CourseName \t|");
		System.out.println("-------------------------------------------------------------------------------");
		System.out.println(batch);
		System.out.println("-------------------------------------------------------------------------------");
	}

	@Override
	public void addStudent() {
		System.out.println("Enter the Student Id: ");
		student.setSid(sc.nextInt());

		System.out.println("Enter the Student Name: ");
		student.setSname(sc.next());

		isStudentAdded = true;
		System.out.println("Student Added!");

	}

	@Override
	public void displayStudent() {
		if (!isCourseAdded) {
			System.out.println("Add Course Id and Name first.");
			addCourse();
		}
		if (!isFacultyAdded) {
			System.out.println("Add Faculty Id and Name first.");
			addFaculty();
		}
		if (!isBatchAdded) {
			System.out.println("Add Batch Id and Name first.");
			addBatch();
		}
		if (!isStudentAdded) {
			System.out.println("Add Student Id and Name first.");
			addStudent();
		}
		student.setBatch(batch);
		System.out.println(
				"------------------------------------------------------------------------------------------------------");
		System.out.println(
				"|StudentId | StudentName |BatchId | BatchName | FacultyId | FacultyName\t| CourseId \t | CourseName \t|");
		System.out.println(
				"------------------------------------------------------------------------------------------------------");
		System.out.println(student);
		System.out.println(
				"-------------------------------------------------------------------------------------------------------");

	}

	@Override
	public void updateDetails() {
//		if (!isCourseAdded) {
//			System.out.println("Add Course Id and Name first.");
//			addCourse();
//		}
//		if (!isFacultyAdded) {
//			System.out.println("Add Faculty Id and Name first.");
//			addFaculty();
//		}
//		if (!isBatchAdded) {
//			System.out.println("Add Batch Id and Name first.");
//			addBatch();
//		}
//		if (!isStudentAdded) {
//			System.out.println("Add Student Id and Name first.");
//			addStudent();
//		}
////		System.out.println("___________________________");
////		System.out.println("|      Update detail       |");
////		System.out.println("----------------------------");
////		System.out.println("|1.| Update Contact number |");
////		System.out.println("|2.| Update Email Address  |");
////		System.out.println("|3.| Update both           |");
////		System.out.println("|__|_______________________|");
////		
////		
////		
////		System.out.println("\nEnter your choice:");  
//
	}

}
