package com.klu;


@component
public class Student {
	
	Course c1;
	public void display()
	{
		System.out.println("Course Name: "+ c1.getCourseName());
	}
}
