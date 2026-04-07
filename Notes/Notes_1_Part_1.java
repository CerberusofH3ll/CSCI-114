public class Notes_1_Part_1 {
	//givermepi => 3.14
	//FatherChild => FatherChild("Bob", "Michael")   => Micheal is Bob's child.
	public static double givemepi() {
		return 3.14;
	}
	
	public static String FatherChild(String father, String child) {
	    return child + " is " + father + "'s child";    
	}
	
	public static void hello3times() {
	    System.out.print("hello,");
	    System.out.print("hello,");
	    System.out.println("hello!");
	}
	
	public static void hello(String name) {
	    System.out.println("Hello " + name );
	}
	
	public static void hello(String last_name, String first_name) {
	    System.out.println("Hello " + first_name + " " + last_name);
	}
	
	public static int giveme5() {
	    return 5;
	}
	
	public static String givemeyourname() {
	    return "Christopher Hell";
	}
	
	//the main method starts here
	public static void main(String[] args) {
	    double value = givemepi();
	    System.out.println(value);
	    String result = FatherChild("Bob", "Michael");
	    System.out.println(result);
	}  
}
