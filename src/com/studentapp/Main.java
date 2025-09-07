package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main4 {
private static List<Student> studentList;
private static Scanner scanner;
	public static void main(String[] args) {
	System.out.println("*****Student Management System***********");
	
	studentList=new ArrayList<Student>();
	scanner = new Scanner(System.in);
	while(true) {
		System.out.println("******Welcome **********");
	System.out.println("Select an option...");
	System.out.println("1. Register a student");
	System.out.println("2. Find Studemt with StudentID");
	System.out.println("3. List all Student information");
	System.out.println("4. List  Student information in sorted order");
	System.out.println("5.Exit");
	int option = scanner.nextInt();
	switch(option) {
	case 1 : enrollStudent(scanner);
	break;
	case 2: findStudentById(scanner);
	break;
	case 3: printAllStudentData();
	break;
	case 4: sortByName();
	break;
	case 5: exit();
	break;
	default : System.out.println("Invalid Option");
	
	}	
	}
	}
		private static void exit() {
			System.out.println("********* Exit *******");
			System.exit(0);
		
		
	}
		private static void printAllStudentData() {
			if(studentList.size()>0) {
			System.out.println("********* Print student DB *******");	
		for (Student student : studentList) {
			student.printStudentinfo();
		}
		System.out.println("-----------**************************----------");	
			}
			else {
				System.err.println("Empty List!!!");
			}
		
	}
		private static void findStudentById(Scanner scanner2) {
		
			Student studentFound=null ;
			System.out.println("Enter the student id");
			String studentId= scanner2.next();
			try {
				studentFound = studentList.stream().filter(student->student.getStudentId().equalsIgnoreCase(studentId))
			.findFirst()
			.orElseThrow(()->new RuntimeException("no data Found "));
			
		}
			catch (RuntimeException e) {
	            System.err.println("Student with ID "+ studentId+" not found.");
	            
	        }
			studentFound.printStudentinfo();

		
	}
		private static void enrollStudent(Scanner scanner2) {
		System.out.println("Enter the Student Name");
		String studentName = scanner2.next();
		
		System.out.println("Enter the Student Age");
		int studentage = scanner2.nextInt();
		
		System.out.println("Enter the Student ID");
		String studentId = scanner2.next();
		
		Student newStudent = new Student(studentName,studentage, studentId);
		studentList.add(newStudent);
		while(true) {
		System.out.println("Enter the courses to enroll (comma separated):.... Type Done to exit");
		String courseName = scanner2.next();
		if (courseName.equalsIgnoreCase("done")) {
			break;
		}
		newStudent.enrollCourse(courseName);
				
		}
		newStudent.printStudentinfo();
	}
		private static void sortByName() {
		Comparator<Student> studentNameComparator = (o1,o2) -> o1.getName().compareTo(o2.getName());
				Collections.sort(studentList, studentNameComparator);
		System.out.println(studentList);
		

	}

	public static Student findStudentById(String studentId) {
		Student result=null ;
		
		try {
		result = studentList.stream().filter(x->x.getStudentId().equalsIgnoreCase(studentId))
		.findFirst()
		.orElseThrow(()->new RuntimeException("no data Found "));
		
	}
		catch (RuntimeException e) {
            System.err.println("Student with ID "+ studentId+" not found.");
            
        }
		return result;
}
}

