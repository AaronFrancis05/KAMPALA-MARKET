
package Item_pkg;
import User_Pkg.Customer;
public  class Item {
    String Name;
    double Quantity;
    double Price;

    public Item(String name, double quantity, double price) {
        Name = name;
        Quantity = quantity;
        Price = price;
    }

    public void displayItem(Customer customer){
        System.out.println("Name:"+Name);
        System.out.println("Quantity: "+Quantity);
        System.out.println("Price: "+Price);
        System.out.println("Purchased By: "+customer.getName());
    }

}
