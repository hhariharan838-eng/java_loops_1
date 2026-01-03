package java_basis;

import java.util.Scanner;

public class age {

	public static void main(String[] args) {
		//Age Program
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your age:");
        int age=sc.nextInt();
        if(age<13) {
        	System.out.println("Child");
        }else if(age<20) {
        	System.out.println("Teenager");
        }else if(age<60){
        	System.out.println("Adult");
        }else {
        	System.out.println("Senior Citizen");
        }
        sc.close();

	}

}
