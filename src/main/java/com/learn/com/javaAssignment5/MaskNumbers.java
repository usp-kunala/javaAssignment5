package com.learn.com.javaAssignment5;

import java.util.Scanner;

public class MaskNumbers {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String Number="1234567890123456";
		String part1=Number.substring(0,4);
		String part2=Number.substring(4,8);
		String part3=Number.substring(8,12);
		String part4=Number.substring(12,16);
		String maskcard="****-****-****-"+part4;
		System.out.println("Credit card number: "+maskcard);	
	}

}
