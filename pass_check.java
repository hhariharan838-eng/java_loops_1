package java_basis;

import java.util.Scanner;

public class pass_check {

	public static void main(String[] args) {
		//Password length check
        Scanner len=new Scanner(System.in);
        System.out.println("Enter a password:");
        String pass=len.nextLine();
        if(pass.length()<8) {
        	System.out.println("Weak password");
        }else {
        	System.out.println("Strong password");
        }
        len.close();
	}

}
