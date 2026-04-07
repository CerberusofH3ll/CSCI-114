public class Notes_6_Part_1
{
    public static void main(String[] args) {
        System.out.println("Hello World!");
        String[] mySleepyStudents = {"Al", "Bob", "Cristina", "Diana", "Frank"};
        int counter;
        for (counter = 0; counter < mySleepyStudents.length; counter = counter +1 )
        {
            System.out.println(mySleepyStudents[counter]);
        }
        String memo = "Memo is my student. He is a nice guy. He is also not to be trusted as I discovered by attending one of his final group meetings before he signed up for the league. I was a different person in that moment.";
        String[] array = memo.split(" ");
        System.out.println("length="+ array.length);
        System.out.println("-------------------------------------");
        for (counter = mySleepyStudents.length-1; counter >=0; counter = counter -1 )
        {
            System.out.println(mySleepyStudents[counter]);
        }
        System.out.println("-------------------------------------");
        for (counter = 0; counter < mySleepyStudents.length; counter = counter +1 )
        {
            System.out.println(mySleepyStudents[mySleepyStudents.length-1-
            counter]);
        }
    }
}
