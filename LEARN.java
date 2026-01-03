package java_basis;

import java.util.Scanner;

public class LEARN {

	public static void main(String[] arg) {
		//PASS or FAIL
		Scanner n1=new Scanner(System.in);
		System.out.println("Enter a Number:");
		int num=n1.nextInt();
		if (num>=40) {
			System.out.println("PASS");
		}else {
			System.out.println("FAIL");
		}
		n1.close();		
	}
}
