public class Notes_6_Part_2
{
    // Java recursive function to solve tower of hanoi puzzle 
    static void towerOfHanoi(int n, char irod, char frod, char mrod) 
    { 
        if (n == 1) 
        { 
            System.out.println("Move disk 1 from rod " +  irod + " to rod " + frod); 
            return; 
        } 
        towerOfHanoi(n-1, irod, mrod, frod); 
        System.out.println("Move disk " + n + " from rod " +  irod + " to rod " + frod); 
        towerOfHanoi(n-1, mrod, frod, irod); 
    } 
      
    //  Driver method 
    public static void main(String args[]) 
    { 
        int n = 4; // Number of disks 
        towerOfHanoi(n, 'A', 'C', 'B');  // A, B and C are names of rods 
    } 
}
