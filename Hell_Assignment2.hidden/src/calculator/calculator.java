package calculator;

import java.lang.Math;
import java.util.Scanner;

public class calculator {
	public static void main(String[] args) {
		int num1, num2, choose;
		
		System.out.println("Please Enter the First Number:");
		Scanner input = new Scanner(System.in);
		num1 = input.nextInt();
		
		System.out.println("Please Enter the Second Number:");
		num2 = input.nextInt();
		
		System.out.println("==============");
		System.out.println("Options:");
		System.out.println("1. Add");
		System.out.println("2. Subtract");
		System.out.println("3. Multiply");
		System.out.println("4. Divide");
		System.out.println("5. Power");
		System.out.println("6. Modulo");
		System.out.println("==============");
		
		System.out.println("Please Select the Calculation Option:");
		choose = input.nextInt();
		
		if (choose == 1) {
			System.out.println("The answer is:");
			System.out.println(num1 + num2);
		}
		
		else if (choose == 2) {
			System.out.println("The answer is:");
			System.out.println(num1 - num2);
		}
		
		else if (choose == 3) {
			System.out.println("The answer is:");
			System.out.println(num1 * num2);
		}
		
		else if (choose == 4) {
			System.out.println("The answer is:");
			System.out.println(num1 * num2);
		}
		
		else if (choose == 5) {
			System.out.println("The answer is:");
			System.out.println(Math.pow(num1, num2));
		}
		
		else if (choose == 6) {
			System.out.println("The answer is:");
			System.out.println(num1 % num2);
		}
		
		else {
			System.out.println("Wrong option!");
		}
	}
}
