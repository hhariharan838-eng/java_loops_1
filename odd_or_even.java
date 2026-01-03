package java_basis;

import java.util.Scanner;

public class odd_or_even {

	public static void main(String[] args) {
		//ODD or EVEN
		Scanner num=new Scanner(System.in);
		System.out.println("Enter a number:");
		int num1=num.nextInt();
		if(num1%2==0) {
			System.out.println("EVEN");
		}else {
			System.out.println("ODD");
		}		
		num.close();
	}

}
