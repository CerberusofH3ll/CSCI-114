public class Notes_5_Part_2
{
    public static void main(String[] args) {
        // TODO Auto-generated method stub
        String[] mySleepyStudents = {"al", "bob", "Charlise", "David", "Elaine", "Frank"}; 
        int index;
        for ( index = 0; index < mySleepyStudents.length; index = index+1 )
        {
            System.out.println(mySleepyStudents[index].toUpperCase());
        }
        System.out.println("-----------------");
        for (String name: mySleepyStudents)
        {
            System.out.println(name);
        }
    }
}
