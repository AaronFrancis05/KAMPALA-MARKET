import User_Pkg.Employee;
import User_Pkg.Customer;
import Item_pkg.Item;
public class Main {
    public static void main(String[] args) {
        Employee emp1 = new Employee("Emp01","Johnson",50000);

        Customer cust1 = new Customer("Cust01","Arabella",1000000);
        Customer cust2 = new Customer("Cust02", "Ritah",570000);

        Item itm1 = new Item("Sugar",5,5000);
        Item itm2 = new Item("Bread",4,2500);

        emp1.DisplayUserInfo();
        System.out.println();
        cust1.DisplayUserInfo();
        System.out.println();
        cust2.DisplayUserInfo();

        System.out.println();
        itm1.displayItem(cust1);
        System.out.println();
        itm2.displayItem(cust2);
    }
}
