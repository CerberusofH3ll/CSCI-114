import java.util.Scanner;

public class Notes_1_Part_2 {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
	    System.out.println("What is your name?");
	    String name = input.nextLine();
	    System.out.println("You said your name is " + name);
	    System.out.println("What is your age?");
	    int age = input.nextInt();
	    System.out.printf("You said you are %d years old.\n", age);
	    //input.nextDouble()
	    System.out.println("How much change do you have in your pocket?");
	    double change = input.nextDouble();
	    System.out.printf("You said you have $%.2f.\n", change);
	    if (age==16) {
	    	System.out.printf("%s, please be ready to be a driver!", name);
	    }
	    
	    else {
	    	if (age < 20 ) {
	    		System.out.printf("%s, how is the teenager life going!", name);
	        }
	    	
	        else {
	        	System.out.printf("%s, enjoy life!", name);
	        }
	    }
	    // if the change is larger than 100.00; then print 
	    // name, you are one rich person!
	    // if (change > 100.00)
	}
}
