public class Notes_4_Part_2 {
    public static int sum(int n)
    {
        int s = 0;
        for (int i =0; i <= n; i=i+1)
        {
            s = s + i;
        }
        return s;
    }
    public static int power(int a, int b)
    {
        int result = 1;
        for (int i =0; i<b; i=i+1) 
        {
            result = result * a;
        }
        return result;
    }
    public static void main(String[] args) {
        for (int i =0; i < 5; i=i+2)
        {
            System.out.println("==================="  + i);
            System.out.println("Hello Class!!!");
            System.out.println("------------------"   + i);
        }
        int n =100;
        System.out.printf("sum of %d to %d is %d\n", 0, n, sum(n) );
        System.out.printf("power of %d to the %d is %d\n", n, 2, power(n,2) );
    }
}