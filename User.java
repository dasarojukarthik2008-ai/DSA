import java.io.Serializable;

public class User implements Serializable {

    String userID;
    String name;
    String password;
    String role;

    public User(String userID,String name,String password,String role){

        this.userID=userID;
        this.name=name;
        this.password=password;
        this.role=role;
    }
}