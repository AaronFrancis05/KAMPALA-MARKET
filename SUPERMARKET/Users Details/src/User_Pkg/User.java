package User_Pkg;

public abstract class User {
    String ID;
    String Name;

    public User(String ID, String name) {
        this.ID = ID;
        Name = name;
    }

    public abstract void DisplayUserInfo();
}
