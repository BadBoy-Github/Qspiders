package com.jpsider.manytomany;

import java.util.Scanner;

import com.jpsider.manytomany.DAO.CoursesDAO;
import com.jpsider.manytomany.DAO.StudentsDAO;

/**
 * Hello world!
 */
public class App {

	static Scanner scn = new Scanner(System.in);
	
	
    public static void main(String[] args) {
    	
    	
    	
        System.out.println("\n\n  /$$$$$$   /$$$$$$  /$$$$$$$  /$$$$$$ /$$$$$$$  /$$$$$$$$ /$$$$$$$   /$$$$$$ \r\n"
        		+ " /$$__  $$ /$$__  $$| $$__  $$|_  $$_/| $$__  $$| $$_____/| $$__  $$ /$$__  $$\r\n"
        		+ "| $$  \\ $$| $$  \\__/| $$  \\ $$  | $$  | $$  \\ $$| $$      | $$  \\ $$| $$  \\__/\r\n"
        		+ "| $$  | $$|  $$$$$$ | $$$$$$$/  | $$  | $$  | $$| $$$$$   | $$$$$$$/|  $$$$$$ \r\n"
        		+ "| $$  | $$ \\____  $$| $$____/   | $$  | $$  | $$| $$__/   | $$__  $$ \\____  $$\r\n"
        		+ "| $$/$$ $$ /$$  \\ $$| $$        | $$  | $$  | $$| $$      | $$  \\ $$ /$$  \\ $$\r\n"
        		+ "|  $$$$$$/|  $$$$$$/| $$       /$$$$$$| $$$$$$$/| $$$$$$$$| $$  | $$|  $$$$$$/\r\n"
        		+ " \\____ $$$ \\______/ |__/      |______/|_______/ |________/|__/  |__/ \\______/ \r\n"
        		+ "      \\__/                                                                    \r\n"
        		+ "                                                                              \r\n"
        		+ "                                                                              \n\n");
        
        System.out.println("This is the student-course many to many relationship. \nHere you can");
        System.out.println("\t1. Create a course\n\t2. Create a student\n\t3. See all course\n\t4. See all students\n\t5. See courses purchased by specific user\n\t6. Purchase a course\n\t7. Cancel a course\n\t8. Update course details\n\t9. Update student details\n\t10. Delete Course\n\t11. Delete Student\n\t12. Exit");
        System.out.print("Please choose any one: ");
        int choice = scn.nextInt();
        
        switch(choice) {
        
        case 1:
        	System.out.println("Creating a course...");
        	System.out.print("Enter course id: ");
        	int courseId = scn.nextInt();
        	scn.nextLine();
        	System.out.print("Enter course name: ");
        	String cName = scn.nextLine();
        	System.out.print("Enter course duration: ");
        	int duration = scn.nextInt();
        	System.out.print("Enter course fees: ");
        	int fees = scn.nextInt();
        	CoursesDAO.createCourse(courseId, cName, duration, fees);
        	break;
        	
        case 2:
        	System.out.println("Creating a student...");
        	System.out.print("Enter student id: ");
        	int studentId = scn.nextInt();
        	scn.nextLine();
        	System.out.print("Enter student name: ");
        	String name = scn.nextLine();
        	System.out.print("Enter student age: ");
        	int age = scn.nextInt();
        	scn.nextLine();
        	System.out.print("Enter email id: ");
        	String email = scn.nextLine();
        	System.out.print("Enter location: ");
        	String location = scn.nextLine();
        	StudentsDAO.createStudent(studentId, name, age, email, location);
        	break;
        	
        case 3:
        	System.out.println("Fetching all courses...");
        	CoursesDAO.getAllCourses();
        	break;
        	
        case 4:
        	System.out.println("Fetching all students...");
        	StudentsDAO.getAllStudents();
        	break;
        	
        case 5:
        	System.out.print("Enter student id: ");
        	int studentId1 = scn.nextInt();
        	StudentsDAO.getPurchasedCourses(studentId1);
        	break;
        	
        case 6:
        	System.out.print("Enter student id: ");
        	int studentId2 = scn.nextInt();
        	StudentsDAO.purchaseCourses(studentId2);
        	break;
        	
        case 7:
        	System.out.print("Enter student id: ");
        	int studentId3 = scn.nextInt();
        	StudentsDAO.cancelCourses(studentId3);
        	break;
        	
        case 8:
        	System.out.println("Here are the available courses: ");
        	CoursesDAO.getAllCourses();
        	System.out.print("Enter course id to be updated: ");
        	int courseId1 = scn.nextInt();
        	CoursesDAO.updateCourse(courseId1);
        	break;
        	
        case 9:
        	System.out.println("Here are the available students: ");
        	StudentsDAO.getAllStudents();
        	System.out.print("Enter student id to be updated: ");
        	int studentId4 = scn.nextInt();
        	StudentsDAO.updateStudent(studentId4);
        	break;
        	
        case 10:
        	System.out.println("Here are the available courses: ");
        	CoursesDAO.getAllCourses();
        	System.out.print("Enter course id to be deleted: ");
        	int courseId2 = scn.nextInt();
        	CoursesDAO.deleteCourse(courseId2);
        	break;
        	
        case 11:
        	System.out.println("Here are the available students: ");
        	StudentsDAO.getAllStudents();
        	System.out.print("Enter student id to be deleted: ");
        	int studentId5 = scn.nextInt();
        	StudentsDAO.deleteStudent(studentId5);
        	break;
        	
        case 12:
        	System.out.println("Exitting......\t\tGoodBye");
        	scn.close();
        	return;
        	
        default:
        	System.out.println("Invalid input!!\nPlease enter number between 1 to 12.");

        }
        main(args);
    }
}
