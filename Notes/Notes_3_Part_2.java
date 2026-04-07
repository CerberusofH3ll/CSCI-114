import java.util.Scanner;

public class Notes_3_Part_2 {
	public static boolean validate(String username, String password) {
		String s_username = "donald";
		String s_password = "214";
		
		if (username.equals(s_username) && password.equals(s_password)) {
			return true;
		}
		
		else {
			return false;
		}
		
	}
	
	public static String getUserName() {
		System.out.println("Please enter your username: ");
		Scanner input = new Scanner(System.in);
		String username = input.nextLine();
		return username;
	}

	public static String getPassword() {
		System.out.println("Please enter your password: ");
		Scanner input = new Scanner(System.in);
		String password = input.nextLine();
		return password;
	}
	
	public static void main(String[] args) {
		String username = getUserName();
		String password = getPassword();
		System.out.printf("Your Username is %s, and Password is %s", username, password);
		
		if ( validate(username, password) == true) {
			System.out.println("You logged in!");
		}
		
		else {
			System.out.println("Wrong username or passoword!");
		}
	}
}