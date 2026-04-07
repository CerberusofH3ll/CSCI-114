import java.util.Scanner;
public class ATM_SIM
{
    static double balance = 200;
    static int choice;
    public static void attempts (int atmpt) {
        int usrname = 000114;
        int pswd = 114;
        int uatmpt, patmpt;
        for (atmpt = 0; atmpt <= 3 || atmpt >= 0; atmpt++) {
            System.out.println("=======================================");
            System.out.println("Please enter your account number: ");
            Scanner input = new Scanner(System.in);
            uatmpt = input.nextInt();
            
            System.out.println("Please enter your password: ");
            patmpt = input.nextInt();
            if (uatmpt == usrname || patmpt == pswd){
                menu();
            }
            else {
                if (atmpt == 1) {
                    System.out.println("\n\n(1st Attempt)");
                    System.out.println("=======================================");
                }
                else if (atmpt == 2) {
                    System.out.println("\n\n(2nd Attempt)");
                    System.out.println("=======================================");
                }
                else if (atmpt == 3) {
                    System.out.println("\n\n(3rd Attempt)");
                    System.out.println("=======================================");
                }
                else {
                    System.out.println("The account number and password doesn't");
                    System.out.println("                match!");
                    System.out.println("Please make sure you have the correct");
                    System.out.println("   Account number and Password,");
                    System.out.println("           and try again");
                }
            }
            if (choice == 4) {
                break;
            }
            else {
                continue;
            }
        }
    }
    public static void menu () {
        System.out.println("=======================================");
        System.out.println("Welcome to the Palomar CSCI114 ATM");
        System.out.println("\n Please choose one of the following:");
        System.out.println(" 1. Deposit Cash");
        System.out.println(" 2. Withdraw Cash");
        System.out.println(" 3. Print Statement");
        System.out.println(" 4. Exit");
        System.out.println("Your Choice: ");
        System.out.println("=======================================");
        Scanner inputm = new Scanner(System.in);
        choice = inputm.nextInt();
        if (choice == 1) {
            deposit();
        }
        else if (choice == 2) {
            withdraw();
        }
        else if (choice == 3) {
            print();
        }
        else if (choice == 4) {
            exit();
        }
        else {
            System.out.println("Please choose again");
            menu();
        }
    }
    public static void deposit () {
        double dep;
        System.out.println("Please enter the amount of deposit");
        System.out.println("          in US dollars:");
        System.out.println("       (For example: 89.75)");
        System.out.println("\n$: ");
        Scanner inputd = new Scanner(System.in);
        dep = inputd.nextDouble();
        if (dep >= 0) {
            balance = balance + dep;
            menu();
        }
        else {
            System.out.println("Input Error! Try again");
            deposit();
        }
    }
    public static void withdraw () {
        double with;
        System.out.println("=======================================");
        System.out.println("Please enter the amount to withdraw");
        System.out.println("          in US dollars:");
        System.out.println("       (For example: 89.75)");
        System.out.println("\n$: ");
        System.out.println("=======================================");
        Scanner inputw = new Scanner(System.in);
        with = inputw.nextDouble();
        if (with >= 0 || balance >= 0) {
            balance = balance - with;
            menu();
        }
        else if (balance < 0) {
            System.out.println("=======================================");
            System.out.println("You can't withdraw more than your total");
            System.out.println("           balance! Try again");
            System.out.println("=======================================");
            withdraw();
        }
        else {
            System.out.println("Input Error! Try again");
            withdraw();
        }
    }
    public static void print() {
        System.out.println("=======================================");
        System.out.println("CSCI114 Bank\n\n");
        System.out.println("Name: Hell, Christopher");
        System.out.println("Account Number 000114\n");
        System.out.println("Current Balance:" + balance);
        System.out.println("CSCI114 Bank.");
        System.out.println("Member of FDIC, Equal Housing Lender!");
        System.out.println("=======================================");
        menu();
    }
    public static void exit() {
        System.out.println("=======================================");
        System.out.println("Thank you for banking with us!");
        System.out.println("Please come back soon.\n\n");
        System.out.println("CSCI114 Bank.");
        System.out.println("Member of FDIC, Equal Housing Lender!");
        System.out.println("=======================================");
    }
    public static void main (String[] args) {
        int atmpt = 0;
        attempts(atmpt);
    }
}
