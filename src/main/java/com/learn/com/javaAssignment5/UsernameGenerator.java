package com.learn.com.javaAssignment5;

import java.util.Scanner;

public class UsernameGenerator {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter your firstname: ");
		String Firstname=sc.nextLine();
		System.out.println("Enter your lastname: ");
		String Lastname=sc.nextLine();
		String name1=Firstname.replace(" ","");
		String name2=Lastname.replace(" ","");
		
		System.out.println("Username= "+name1.toLowerCase()+"."+name2.toLowerCase());
	}

}
