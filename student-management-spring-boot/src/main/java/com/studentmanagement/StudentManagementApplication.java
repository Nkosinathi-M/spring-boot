package com.studentmanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StudentManagementApplication {

	/*
	On PowerShell
		Step 1. See what's holding the port: netstat -ano | findstr :8081
		Step 2: Kill that process: taskkill /PID 12345 /F
				--> Replace 12345 with the actual number from your output
		Step 3: Run again
			Click the green Run arrow in IntelliJ. It should now start cleanly.
	 */
	public static void main(String[] args) {
		SpringApplication.run(StudentManagementApplication.class, args);

		/*Student studentObj = new Student(
				224215809L,
				"Nkosinathi",
				"Mahlangu",
				"Male",
				"224215809@edu.uj.ac.za",
				"0768263641");

		System.out.println(studentObj.toString());*/
	}



}
