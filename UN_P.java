package java_basis;

import java.util.Scanner;

public class UN_P {

	public static void main(String[] args) {
		//userName and Password

        String correctUsername = "admin";
        String correctPassword = "1234";

        Scanner st = new Scanner(System.in);

        System.out.print("Enter Username: ");
        String username = st.nextLine();

        System.out.print("Enter Password: ");
        String password = st.nextLine();

       
        if (username.equals(correctUsername) && password.equals(correctPassword)) {
            System.out.println("Login Successful");
        } else {
            System.out.println("Invalid Credentials");
        }
        st.close();
	}

}
