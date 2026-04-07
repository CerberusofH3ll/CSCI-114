class Notes_7_Part_4{
    String owner;
    double balance;
    public Notes_7_Part_4()
    {
        owner ="";
        balance = 0.0;
    }
    //overloading
    public Notes_7_Part_4(String name)
    {
        owner = name;
        balance = 0.0;
    }
    public Notes_7_Part_4(String name, double balance)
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
    public String toString() {
        String s = "BankAccount [owner=" + owner + ", balance=" + balance + "]";
        return s;
    }
    public void setOwner(String name)
    {
        owner = name;
    }
    public double getBalance()
    {
        return balance;
    }
}