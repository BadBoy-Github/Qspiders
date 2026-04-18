package com.jpsider.manytomany.DAO;

import java.util.List;
import java.util.Scanner;

import com.jpsider.manytomany.Entity.Courses;
import com.jpsider.manytomany.Entity.Students;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class CoursesDAO {
	
	static EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
	static EntityManager manager = factory.createEntityManager();
	static EntityTransaction transaction = manager.getTransaction();
	static Scanner scn = new Scanner(System.in);
	
	public static void createCourse(int courseId, String cName, int duration, int fees) {
		Courses course = new Courses();
		course.setCourseId(courseId);
		course.setcName(cName);
		course.setDuration(duration);
		course.setFees(fees);
		
		transaction.begin();
		manager.persist(course);
		transaction.commit();
		
		System.out.println("Course added successfully!!");
	}
	
	public static void getAllCourses() {
		String query = "select c from Courses c";
		List<Courses> courseList = manager.createQuery(query, Courses.class).getResultList();
		if(courseList.size()!=0) {
			for(Courses course : courseList) {
				System.out.println(course.getCourseId() + ". " + course.getcName());
				System.out.println("Duration: " + course.getDuration() + " days");
				System.out.println("Fees: ₹" + course.getFees());
				System.out.println("------------------------");
			}
		} else {
			System.out.println("Sorry\nCourse bag is empty now...");
		}
	}
	
	public static void updateCourse(int courseId) {
		Courses course = manager.find(Courses.class, courseId);
		
		if(course!=null) {
			System.out.println("Course details: ");
			System.out.println(course.getCourseId() + ". " + course.getcName());
			System.out.println("Duration: " + course.getDuration() + " days");
			System.out.println("Fees: ₹" + course.getFees());
			
			System.out.println("You can update\n\t1. Name of the course\n\t2. Duration of the course\n\t3. Fees of the course\n\t4. Exit");
			System.out.print("Enter your choice: ");
			int choice = scn.nextInt();
			
			switch(choice) {
			case 1:
				scn.nextLine();
				System.out.print("Enter updated name: ");
				String newName = scn.nextLine();
				course.setcName(newName);
				transaction.begin();
				manager.persist(course);
				transaction.commit();
				System.out.println("Course name updated successfully!!");
				break;
				
			case 2:
				System.out.print("Enter updated duration: ");
				int newDuration = scn.nextInt();
				course.setDuration(newDuration);
				transaction.begin();
				manager.persist(course);
				transaction.commit();
				System.out.println("Course duration updated successfully!!");
				break;
				
			case 3:
				System.out.print("Enter updated fees: ");
				int newFees = scn.nextInt();
				course.setFees(newFees);
				transaction.begin();
				manager.persist(course);
				transaction.commit();
				System.out.println("Course fees updated successfully!!");
				break;
				
			case 4:
				System.out.println("Exitting...");
				break;
				
			default:
				System.out.println("Invalid Choice!!\t\tExitting...");
			}
		} else {
			System.out.println("Course with id " + courseId + " not found!!");
		}
	}
	
	public static void deleteCourse(int courseId) {
		Courses course = manager.find(Courses.class, courseId);
		
		if(course!=null) {
			System.out.println("Course Details: ");
			System.out.println(course.getCourseId() + ". " + course.getcName());
			System.out.println("Duration: " + course.getDuration() + " days");
			System.out.println("Fees: ₹" + course.getFees()+ "\n");
			System.out.print("Do you definitely want to delete this course? (y/n): ");
			char choice = scn.next().charAt(0);
			
			if(choice=='y' || choice=='Y') {
				String query = "select s from Students s";
				List<Students> studentList = manager.createQuery(query, Students.class).getResultList();
				
				transaction.begin();
				if(studentList.size()!=0) {
					for(Students student : studentList) {
						List<Courses> courseList = student.getCourses();
						if(courseList.size()!=0) {
							boolean found = false;

							for(int i = 0; i < courseList.size(); i++) {
							    if(courseList.get(i).getCourseId() == courseId) {
							        courseList.remove(i);
							        found = true;
							        break;
							    }
							}

							if(found) {
							    student.setCourses(courseList);
							}					}
						manager.persist(student);
					}
					manager.remove(course);
					transaction.commit();
					System.out.println("Course deleted successfully!!");
				} else {
					System.out.println("Students not found!!");
					transaction.begin();
					manager.remove(course);
					transaction.commit();
					System.out.println("Course deleted successfully!!");
				}
			} else if (choice=='n' || choice=='N') {
				System.out.println("The course has not been removed. It is still available and can be accessed at your convenience.");
			} else {
				System.out.println("Invalid choice!!\t\tExitting...");
			}
		} else {
			System.out.println("Course with id " + courseId + " not found!!");
		}
	}

}
