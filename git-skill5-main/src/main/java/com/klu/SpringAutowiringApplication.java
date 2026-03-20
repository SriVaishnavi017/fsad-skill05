package com.klu;

import java.util.Scanner;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class SpringAutowiringApplication {

	public static void main(String[] args) {
		
		// Load Spring Context from XML
		ApplicationContext context = 
			new ClassPathXmlApplicationContext("applicationContext.xml");
		
		// Get Student bean
		Student student = context.getBean(Student.class);
		
		// Get Course bean
		Course course = context.getBean(Course.class);
		
		// Create Scanner for user input
		Scanner scanner = new Scanner(System.in);
		
		try {
			System.out.println("\n========== Spring Autowiring Demo ==========");
			System.out.println("Enter Student Details:");
			System.out.println("==========================================\n");
			
			// Input Student Details
			System.out.print("Enter Student ID: ");
			int studentId = scanner.nextInt();
			scanner.nextLine(); // Consume newline
			
			System.out.print("Enter Student Name: ");
			String studentName = scanner.nextLine();
			
			System.out.print("Enter Gender: ");
			String studentGender = scanner.nextLine();
			
			// Set student details
			student.setId(studentId);
			student.setName(studentName);
			student.setGender(studentGender);
			
			// Input Course Details
			System.out.println("\nEnter Course Details:");
			
			System.out.print("Enter Course ID: ");
			int courseId = scanner.nextInt();
			scanner.nextLine(); // Consume newline
			
			System.out.print("Enter Course Name: ");
			String courseName = scanner.nextLine();
			
			System.out.print("Enter Date of Completion (DD-MMM-YYYY): ");
			String completionDate = scanner.nextLine();
			
			// Set course details
			course.setId(courseId);
			course.setCourse(courseName);
			course.setDateOfCompletion(completionDate);
			
			// Display student details with autowired course
			student.display();
			
		} catch (Exception e) {
			System.err.println("Error: " + e.getMessage());
		} finally {
			scanner.close();
			// Close context
			((ClassPathXmlApplicationContext) context).close();
		}
	}

}
