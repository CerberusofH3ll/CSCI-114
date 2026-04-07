public class Notes_3_Part_1 {
	public static void myhello() {
		System.out.println("Hello Hello!");
    }
	
    public static String hello() {
        return "Hello Hello!";
    }
    
    public static int add(int a, int b) {
        return a+b;
    }
    
    public static String weekOfTheDay(int number) {
        String dateName="";
        if(number==0) 
            dateName = "Sunday";
        if(number==1)
            dateName = "Monday";    
        return dateName;
    }
    
    // System.out.println(weekOfTheDay(4))  ==> Thursday  
    public static String myName(String first, String last) {
      return first + " " + last;   
    }
    
    public static void main(String[] args) {
        System.out.println("---------------");
        System.out.println("Hello CSCI114!");
        myhello();
        System.out.println("---------------");
        String message = hello();
        System.out.println(message);
        String name = myName("Gheni", "Abla");
        System.out.println(name);
        //String datename = weekOfTheDay(1);
        //System.out.println(datename);
        System.out.println(weekOfTheDay(1));
    }
}