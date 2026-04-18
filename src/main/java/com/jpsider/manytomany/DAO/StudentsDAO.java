package com.jpsider.manytomany.DAO;

import java.util.List;
import java.util.Scanner;

import com.jpsider.manytomany.Entity.Courses;
import com.jpsider.manytomany.Entity.Students;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class StudentsDAO {
	
	static EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
	static EntityManager manager = factory.createEntityManager();
	static EntityTransaction transaction = manager.getTransaction();
	static Scanner scn = new Scanner(System.in);
	
	public static void createStudent(int studentId, String name, int age, String email, String location) {
		
		Students student = new Students();
		student.setStudentId(studentId);
		student.setName(name);
		student.setAge(age);
		student.setEmail(email);
		student.setLocation(location);
		
		transaction.begin();
		manager.persist(student);
		transaction.commit();
		System.out.println("New student created successfully!!!");
		
	}
	
	public static void getAllStudents() {
		String query = "select s from Students s";
		List<Students> studentList = manager.createQuery(query, Students.class).getResultList();
		
		if(studentList.size()!=0) {
			for(Students student : studentList) {
				System.out.println(student.getStudentId() + ". " + student.getName());
				System.out.println("Age: " + student.getAge());
				System.out.println("Email ID: " + student.getEmail());
				System.out.println("Location: " + student.getLocation());
				System.out.println("------------------------------------");
			}
		} else {
			System.out.println("Sorry\nCourse bag is empty now...");
		}
	}
	
	public static void getPurchasedCourses(int studentId) {
		Students student = manager.find(Students.class, studentId);
		
		if(student!=null) {
			System.out.println("=============================");
			System.out.println(student.getStudentId() + ". " + student.getName());
			System.out.println("=============================");
			List<Courses> courseList = student.getCourses();
			if(courseList.size()!=0) {
				for(Courses course : courseList) {
					System.out.println(course.getCourseId() + ". " + course.getcName());
					System.out.println("Duration: " + course.getDuration() + " days");
					System.out.println("Fees: ₹" + course.getFees());
					System.out.println("------------------------");
				}
			} else {
				System.out.println("Student with id " + studentId + " didn't have any course purchased.\nConsider purchasing a course!!");
			}
		} else {
			System.out.println("Student with id " + studentId + " not found!!");
		}
	}
	
	public static void purchaseCourses(int studentId) {
		Students student = manager.find(Students.class, studentId);
		
		if(student!=null) {
			boolean take = true;
			do {
				System.out.println("Here comes the available courses:\n");
				CoursesDAO.getAllCourses();
				System.out.println("\n");
				System.out.print("Enter course id you want to purchase: ");
				int courseId = scn.nextInt();
				
				Courses course = manager.find(Courses.class, courseId);
				if(course!=null) {
					List<Courses> courseList = student.getCourses();
					courseList.add(course);
					student.setCourses(courseList);
					
					transaction.begin();
					manager.persist(student);
					transaction.commit();
					
					System.out.println(course.getcName() + " course with id " + courseId + " added to the user " + student.getName() + " - " + student.getStudentId());
				} else {
					System.out.println("Course with id " + courseId + " not found!!");
				}
				
				System.out.print("Do you want to take another course? (y/n): ");
				char choice = scn.next().charAt(0);				
				if(choice=='n' || choice=='N') {
					take = false;
				} else if(choice=='y' || choice=='Y') {
					take = true;
				} else {
					System.out.println("Invalid choice. \t\tExitting....");
					take = false;
				}
			} while(take);
			
		} else {
			System.out.println("Student with id " + studentId + " not found!!");
		}
	}
	
	public static void cancelCourses(int studentId) {
Students student = manager.find(Students.class, studentId);
		
		if(student!=null) {
			boolean give = true;
			do {
				System.out.println("Here comes the courses you have taken:\n");
				StudentsDAO.getPurchasedCourses(studentId);
				System.out.println("\n");
				System.out.print("Enter course id you want to cancel: ");
				int courseId = scn.nextInt();
				List<Courses> courseList = student.getCourses();
				for(Courses course : courseList) {
					if(course.getCourseId()==courseId) {
						courseList.remove(course);
						student.setCourses(courseList);
						transaction.begin();
						manager.persist(student);
						transaction.commit();
						
						System.out.println(course.getcName() + " course with id " + courseId + " removed from the user " + student.getName() + " - " + student.getStudentId());
					} else {
						System.out.println("You have not purchased a course with id " + courseId + " !!");
					}
				}
				
					
				System.out.print("Do you want to cancel another course? (y/n): ");
				char choice = scn.next().charAt(0);				
				if(choice=='n' || choice=='N') {
					give = false;
				} else if(choice=='y' || choice=='Y') {
					give = true;
				} else {
					System.out.println("Invalid choice. \t\tExitting....");
					give = false;
				}
			} while(give);
			
		} else {
			System.out.println("Student with id " + studentId + " not found!!");
		}
	}
	
	public static void updateStudent(int studentId) {
		Students student = manager.find(Students.class, studentId);
		
		if (student!=null) {
			System.out.println("Student Details: ");
			System.out.println(student.getStudentId() + ". " + student.getName());
			System.out.println("Age: " + student.getAge());
			System.out.println("Email ID: " + student.getEmail());
			System.out.println("Location: " + student.getLocation());
			
			System.out.println("You can update\n\t1. Name of the student\n\t2. Age of the student\n\t3. Email Id of the student\n\t4. Location of the student\n\t5. Exit");
			System.out.print("Enter your choice: ");
			int choice = scn.nextInt();
			
			switch(choice) {
			
			case 1:
				scn.nextLine();
				System.out.print("Enter updated name: ");
				String newName = scn.nextLine();
				student.setName(newName);
				transaction.begin();
				manager.persist(student);
				transaction.commit();
				System.out.println("Student name updated successfully!!");
				break;
				
			case 2:
				System.out.print("Enter updated age: ");
				int newAge = scn.nextInt();
				student.setAge(newAge);
				transaction.begin();
				manager.persist(student);
				transaction.commit();
				System.out.println("Student age updated successfully!!");
				break;
				
			case 3:
				scn.nextLine();
				System.out.print("Enter updated email id: ");
				String newEmail = scn.nextLine();
				student.setEmail(newEmail);
				transaction.begin();
				manager.persist(student);
				transaction.commit();
				System.out.println("Student email updated successfully!!");
				break;
				
			case 4:
				scn.nextLine();
				System.out.print("Enter updated location: ");
				String newLoc = scn.nextLine();
				student.setLocation(newLoc);
				transaction.begin();
				manager.persist(student);
				transaction.commit();
				System.out.println("Student location updated successfully!!");
				break;
			
			case 5:
				System.out.println("Exitting...");
				break;

			default:
				System.out.println("Invalid Choice!!\t\tExitting...");
			}
		} else {
			System.out.println("Student with id " + studentId + " not found!!");
		}
	}
	
	public static void deleteStudent(int studentId) {
		Students student = manager.find(Students.class, studentId);
		
		if(student!=null) {
			System.out.println("Student Details: ");
			System.out.println(student.getStudentId() + ". " + student.getName());
			System.out.println("Age: " + student.getAge());
			System.out.println("Email ID: " + student.getEmail());
			System.out.println("Location: " + student.getLocation());
			
			System.out.print("Do you definitely want to delete this student? (y/n): ");
			char choice = scn.next().charAt(0);
			
			if(choice=='y' || choice=='Y') {
				transaction.begin();
				manager.remove(student);
				transaction.commit();
				System.out.println("Student with id " + studentId + " deleted successfully.");
			} else if (choice=='n' || choice=='N') {
				System.out.println("The student has not been removed. He will still have access to the courses.");
			} else {
				System.out.println("Invalid choice!!\t\tExitting...");
			}
		} else {
			System.out.println("Student with id " + studentId + " not found!!");
		}
	}

}
