package User_Pkg;

public class Employee extends User{
    double Salary;

    public Employee(String ID, String name, double salary) {
        super(ID, name);
        Salary = salary;
    }

    @Override
    public void DisplayUserInfo(){
        System.out.println("Employee ID "+ID);
        System.out.println("Employee name: "+Name);
        System.out.println("Employee Salary "+Salary);
    }
}