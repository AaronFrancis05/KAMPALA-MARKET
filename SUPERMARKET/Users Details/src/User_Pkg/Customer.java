package User_Pkg;

public class Customer extends User {
    double AccountBalance;

    public Customer(String ID, String name, double accountBalance) {
        super(ID, name);
        AccountBalance = accountBalance;
    }

    @Override
    public void DisplayUserInfo() {
        System.out.println("Customer ID " + ID);
        System.out.println("Customer Name: " + Name);
        System.out.println("Customer Salary " + AccountBalance);
    }
}