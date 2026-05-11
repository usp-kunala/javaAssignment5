package com.learn.com.javaAssignment5;

import java.util.Scanner;

public class PasswordStrengthChecker {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		boolean hasUpper=false;
		boolean hasLower=false;
		boolean hasDigit=false;
		boolean hasSpecialCharacter= false;
		System.out.println("Enter Password: ");
		String password=sc.nextLine();
		for(char ch:password.toCharArray()) {
				if(Character.isUpperCase(ch)) hasUpper=true;
				if(Character.isLowerCase(ch)) hasLower=true;
				if(Character.isDigit(ch)) hasDigit=true;
				if(!Character.isLetterOrDigit(ch)) hasSpecialCharacter=true;
		}
				if(password.length()>=8 && hasDigit && hasLower && hasUpper && hasSpecialCharacter) {
					System.out.println("Strong Password");
			}else {
				System.out.println("Weak Password");
			}
		}
}
