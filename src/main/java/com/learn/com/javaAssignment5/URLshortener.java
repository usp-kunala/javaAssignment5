package com.learn.com.javaAssignment5;

import java.util.Scanner;

public class URLshortener {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter article title: ");
		String title= sc.nextLine();
		title=title.toLowerCase();
		title=title.replaceAll("[^a-z0-9]","");
		title=title.trim();
		title=title.replaceAll(" ", "-");
		System.out.println("URL slug: "+title);
		
	}

}
