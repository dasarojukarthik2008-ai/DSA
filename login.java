import java.util.*;

public class login {

    public static User loginUser(Scanner sc){

        LinkedList<User> users=register.users;

        System.out.println("\n--- LOGIN ---");

        System.out.print("User ID: ");
        String id=sc.nextLine();

        System.out.print("Password: ");
        String pass=sc.nextLine();

        // LINEAR SEARCH
        for(int i=0;i<users.size();i++){

            User u=users.get(i);

            if(u.userID.equals(id) &&
               u.password.equals(pass)){

                System.out.println("Login Successful");
                return u;
            }
        }

        System.out.println("Invalid Credentials");
        return null;
    }
}