package com.studentapp;

public class Main {

	public static void main(String[] args) {
	System.out.println("*****Student Management System***********");
	System.out.println("******Welcome **********");
	
	Student s1;
	s1=new Student("Kajal", 22, "S-1");
	s1.enrollCourse("Java");
	s1.enrollCourse("C#");
	s1.enrollCourse("DSA");
	s1.enrollCourse("Devops");
	//System.out.println(s1);
	s1.printStudentinfo();
	
	Student s2=new Student("Uday ", 25, "S-2");
	s2.enrollCourse("Java");
	//System.out.println(s2);
	s2.printStudentinfo();
	
	Student s3=new Student("Ritu ", 25, "S-3");
	s3.enrollCourse("Devops");
	//System.out.println(s3);
	s3.printStudentinfo();

	}

}
