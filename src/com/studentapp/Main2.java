package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main2 {
private static List<Student> studentList;
	public static void main(String[] args) {
	System.out.println("*****Student Management System***********");
	System.out.println("******Welcome **********");
	studentList=new ArrayList<Student>();
	
	Student s1;
	s1=new Student("Kajal", 22, "S-1");
	s1.enrollCourse("Java");
	s1.enrollCourse("C#");
	s1.enrollCourse("DSA");
	s1.enrollCourse("Devops");
	
	Student s2=new Student("Uday ", 25, "S-2");
	s2.enrollCourse("Java");
	
	Student s3=new Student("Ritu ", 25, "S-3");
	s3.enrollCourse("Devops");
	
	Student s4=new Student("Ajinkya ", 25, "S-4");
	s4.enrollCourse("Java");
	studentList.add(s1);
	studentList.add(s2);
	studentList.add(s3);
	studentList.add(s4);
	Student result=findStudentById("S-2");
	System.out.println("Student found: "+result);
	sortByName();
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

