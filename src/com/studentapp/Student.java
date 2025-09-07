package com.studentapp;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Student {

	private String name;
	private int age;
	private String studentId;
	private List<String> courses;

	public Student(String name, int age, String studentId) {
		super();
		if (validateAge(age) && validateName(name) && validateStudentId(studentId)) {
			this.age = age;
			this.name = name;
			this.age = age;
			this.studentId = studentId;
			courses = new ArrayList<String>(); // Intialization of courses !!
		}
	}

	private boolean validateStudentId(String studentId) {
		String studentIdRegex = "^S-\\d+$";// S-123
		Pattern studentIdPattern = Pattern.compile(studentIdRegex);
		Matcher studentIdMatcher = studentIdPattern.matcher(studentId);
		if (studentIdMatcher.matches()) {
			return true;
		} else {
			System.err.println("Invalid Student Id!!! should start with S- followed by numbers");
			return false;
		}
	}

	public void enrollCourse(String course) {
		if (validateCourseName(course)) {

			// check if already enrolled
			if (!courses.contains(course)) {
				courses.add(course);
				System.out.println(name + " has enrolled in the course: " + course + "  Successfully");

			} else {

				System.err.println("Already enrolled in this course: " + course);
			}
		}

	}

	public void printStudentinfo() {
		System.out.println("************** Student Information ********** ");
		System.out.println("Student Name: " + name);
		System.out.println("Student Age: " + age);
		System.out.println("Student id: " + studentId);
		System.out.println("Enrolled for: " + courses);
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", studentId=" + studentId + ", courses=" + courses + "]";
	}

	// Validation Methods

	public boolean validateAge(int age) {
		if (age >= 18 && age <= 30) {
			return true;
		} else {
			System.err.println("Invalid Age!!! should be between 18 to 30");
			return false;
		}
	}

	public boolean validateName(String name) {
		// kajal
		String nameRegex = "^[a-zA-Z\\s]+$";
		Pattern namePattern = Pattern.compile(nameRegex);
		Matcher nameMatcher = namePattern.matcher(name);
		if (nameMatcher.matches()) {
			return true;
		} else {
			System.err.println("Invalid Name!!! should not contain numbers or special characters");
			return false;
		}
	}

	public boolean validateCourseName(String course) {

		if (course.equalsIgnoreCase("Java") || course.equalsIgnoreCase("DSA") || course.equalsIgnoreCase("Devops")) {
			return true;
		} else {
			System.err.println("Invalid Course Name!!! should be Java, DSA,DEVOPS");
			return false;
		}
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public String getStudentId() {
		return studentId;
	}

	public List<String> getCourses() {
		return courses;
	}

}
