import java.io.*;
import java.util.*;

public class DataStore {

    private static final String USER_FILE = "users.dat";
    private static final String COMPLAINT_FILE = "complaints.dat";

    // Save Users
    public static void saveUsers(LinkedList<User> users) {

        try {

            ObjectOutputStream out =
                    new ObjectOutputStream(new FileOutputStream(USER_FILE));

            out.writeObject(users);

            out.close();

        } catch(Exception e) {

            System.out.println("Error saving users");
        }
    }

    // Load Users
    public static LinkedList<User> loadUsers() {

        LinkedList<User> users = new LinkedList<>();

        try {

            ObjectInputStream in =
                    new ObjectInputStream(new FileInputStream(USER_FILE));

            users = (LinkedList<User>) in.readObject();

            in.close();

        } catch(Exception e) {

            // file not found on first run
        }

        return users;
    }

    // Save Complaints
    public static void saveComplaints(HashMap<String, Complaint> complaints) {

        try {

            ObjectOutputStream out =
                    new ObjectOutputStream(new FileOutputStream(COMPLAINT_FILE));

            out.writeObject(complaints);

            out.close();

        } catch(Exception e) {

            System.out.println("Error saving complaints");
        }
    }

    // Load Complaints
    public static HashMap<String, Complaint> loadComplaints() {

        HashMap<String, Complaint> complaints = new HashMap<>();

        try {

            ObjectInputStream in =
                    new ObjectInputStream(new FileInputStream(COMPLAINT_FILE));

            complaints = (HashMap<String, Complaint>) in.readObject();

            in.close();

        } catch(Exception e) {

            // first run
        }

        return complaints;
    }
}