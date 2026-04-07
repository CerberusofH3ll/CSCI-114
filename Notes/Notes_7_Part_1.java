public class Notes_7_Part_1 {
    public static void main(String[] args) {
        //1. explictly declare the size
        String[] weekdays = new String[7];
        weekdays[0] = "Sunday";
        weekdays[1] = "Monday";
        weekdays[2] = "Tuesday";
        weekdays[3] = "Wednesday";
        weekdays[4] = "Thursday";
        weekdays[5] = "Friday";
        weekdays[6] = "Saturday";
        for ( String day:weekdays)
            System.out.println(day);
        //2. declare the array size implicitly
        int[] monthdays = {31, 29, 31,30,31,30,31,31,30,31,30, 31};
        monthdays[1] = 28;
        for (int i =0; i< monthdays.length; i = i+1 )
            System.out.println(monthdays[i]);
        for (int item: monthdays)
            System.out.println(item);
    }
}