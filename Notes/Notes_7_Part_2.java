public class Notes_7_Part_2
{
    public static void main(String[] args) {
        BankAccount[] ba = new BankAccount[3];
        ba[0] = new BankAccount();
        ba[1] = new BankAccount("Mr. Trump");
        ba[2] = new BankAccount("Mr. Pence", 99999.99);
        for (BankAccount one: ba)
            one.deposit(1000.00);
    }
}
class BankAccount{
    String owner;
    double balance;
    public BankAccount()
    {
        owner ="";
        balance = 0.0;
    }
    //overloading
    public BankAccount(String name)
    {
        owner = name;
        balance = 0.0;
    }
    public BankAccount(String name, double balance)
    {
        owner = name;
        this.balance = balance;
    }
    public void deposit(double amount)
    {
        balance = balance + amount;
    }
    public void withdraw(double amount)
    {
        balance = balance - amount;
    }
}
