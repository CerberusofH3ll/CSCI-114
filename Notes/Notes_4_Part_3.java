public class Notes_4_Part_3
{
    public static double avg(int m, int n)
    {
        double sum = 0.0;
        int counter =0;
        for ( int i = m; i <= n; i=i+1)
        {
            sum = sum + i;
            counter = counter +1;
        }
        //return sum/(m-n+1);
        return sum/counter;
    }
    public static void main(String[] args) {
        int a = 5;
        int b = 7;
        double c;
        c = avg(a, b);
        System.out.printf("avg(%d, %d)=%f\n", a, b, avg(a,b));
    }
}
