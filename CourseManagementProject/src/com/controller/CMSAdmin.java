package com.controller;
import java.util.Scanner;
import com.Service.CMSService;
import com.serviceImpl.CMSserviceImpl;

public class CMSAdmin {
	public static void main(String[] args) {
		System.out.println("***WELCOME TO COURSE MANAGEENT SYSTEM*** ");
		Scanner sc = new Scanner(System.in);
		boolean flag = true;

		CMSService cms = new CMSserviceImpl();

		while (flag) {
			System.out.println("_______________________________");
			System.out.println("|             CMS             |");
			System.out.println("-------------------------------");
			System.out.println("|1.| Add Course Details       |");
			System.out.println("|2.| Show Course Details      |");
			System.out.println("|3.| Add Faculty Details      |");
			System.out.println("|4.| Show Faculty Details     |");
			System.out.println("|5.| Add Batch Details        |");
			System.out.println("|6.| Show Batch Details       |");
			System.out.println("|7.| Add Student Details      |");
			System.out.println("|8.| Show Student Details     |");
			System.out.println("|9.| Update Details           |");
			System.out.println("|0.| Exit                     |");
			System.out.println("|__|__________________________|");

			System.out.println("\nEnter your choice between 1 to 9: ");
			int ch = sc.nextInt();

			switch (ch) {
			case 1:
				cms.addCourse();
				break;
			case 2:
				cms.displayCourse();
				break;
			case 3:
				cms.addFaculty();
				break;
			case 4:
				cms.displayFaculty();
				break;
			case 5:
				cms.addBatch();
				break;
			case 6:
				cms.displayBatch();
				break;
			case 7:
				cms.addStudent();
				break;
			case 8:
				cms.displayStudent();
				break;
			case 9:
				cms.updateDetails();
				break;
			case 0:
				flag = false;
				break;
			default:
				System.out.println("Enter valid choice!");
			}

		}
		
		System.out.println("**Thankyou!!!**");
	       sc.close();
	}

}
