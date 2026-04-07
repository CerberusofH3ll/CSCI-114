import java.util.Scanner;

public class Notes_5_Part_1
{
    public static void main(String[] args) {
        //String[] names = new String[3];
        String[] names = {"Al", "Bob", "Chuck"};
        int[] ages = {17, 21, 19};
        double[] grades = new double[3];
        Scanner input = new Scanner(System.in);
        for (int i =0; i < names.length; i = i+1)
        {
            System.out.printf("Please enter %s's grade:", names[i]);
            grades[i] = input.nextDouble();
        }
        System.out.printf("%10s %10s %10s\n", "names", "age", "grade");
        System.out.println("-----------------------------------------");
        for (int i =0; i < names.length; i = i +1)
        {
            System.out.printf("%10s %10d %10.2f\n", names[i], ages[i], grades[i]);
        }
    }
}
