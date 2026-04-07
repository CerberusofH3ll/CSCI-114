import java.lang.Math;
public class Notes_4_Part_1 {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        double base = 3.6783;
        double exponent = 4;
        double result = Math.pow(base, exponent);
        System.out.println(base + "^" + exponent + "=" + result);
        System.out.printf("%f^%f=%f\n", base, exponent, result);
        System.out.printf("ceil(%f)=%f\n", base, Math.ceil(base));
        System.out.printf("floor(%f)=%f\n", base, Math.floor(base));
        System.out.printf("Math.PI=%f\n", Math.PI);
    }
}