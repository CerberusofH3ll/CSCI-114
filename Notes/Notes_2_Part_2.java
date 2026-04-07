/**
* This is BMI calculator
* 
https://www.nhlbi.nih.gov/health/educational/lose_w
t/BMI/bmicalc.
htm
* @author Gheni Abla
* @version V0.2
*/
import java.util.Scanner;

public class Notes_2_Part_2 {
	public static double step1() {
		System.out.println("Please enter your height in inches:");
	    Scanner input = new Scanner(System.in);
	    double h = input.nextDouble();
	    return h;
	}
	
	public static double step2(){
	    System.out.println("Please enter your weight in pounds:");
	    Scanner input = new Scanner(System.in);
	    double w = input.nextDouble();
	    return w;
	}
	
	public static double step12(String message){
	    System.out.println(message);
	    Scanner input = new Scanner(System.in);
	    double value = input.nextDouble();
	    return value;
	}
	
	public static double step3(double h, double w) {
		double b;
	    b = 703.0 * w / (h * h);
	    return b;
	}
	
	public static String step4(double b) {
		/*
	     * Underweight = <18.5
	     * Normal weight = 18.529.9
	     * Obesity = BMI of 30 or greater
	     */
	    String category;
	    if (b <= 18.5) {
	        category="Underweight";
	    }
	    
	    else {
	    	if (b < 25) {
	    		category= "Normal weight";
	    	}
	    	
	    	else {
	    		if (b < 30) {
	    			category = "Overweight";
	    		}
	               
	    		else {
	    			category = "Obesity";
	    		}
	    	}
	    }
	    return category;
	}
	
	public static void main(String[] args) {   
	    double height, weight, bmi; 
	    String cat;
	    
	    //Step1: capture user's height
	    //height = step1();
	    height = step12("Please enter your height in inches:");
	    System.out.println("You entered:" + height);
	    
	    //Step2: capture user's wieght
	    //weight = step2();
	    weight = step12("Please enter your weight in pounds:");
	    System.out.println("You entered:" + weight);
	    
	    //Step3: calculate the BMI
	    bmi = step3(height, weight);
	    System.out.printf("Your BMI is: %.2f\n", bmi);
	   
	    //Step4: Print out the catogery
	    cat = step4(bmi);
	    System.out.println("Your BMI category is: " + cat);
	}
}