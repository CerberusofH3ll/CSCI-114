public class Notes_7_Part_3
{
    public static void main(String[] args) {
        Notes_7_Part_4 myAccount = new Notes_7_Part_4();
        myAccount.setOwner("Gheni Abla");
        System.out.println(myAccount.getBalance());
        myAccount.deposit(100);
        System.out.println(myAccount);
        myAccount.deposit(500.00);
        System.out.println(myAccount);
        myAccount.withdraw(50);
        System.out.println(myAccount);
    }
}
