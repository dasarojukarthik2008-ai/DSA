import java.util.*;

public class trackcomplaint {

    public static void trackComplaint(Scanner sc){

        HashMap<String,Complaint> complaints=
                problems.complaintMap;

        System.out.print("Enter Complaint ID: ");
        String id=sc.nextLine();

        Complaint c=complaints.get(id);

        if(c==null){

            System.out.println("Complaint Not Found");
            return;
        }

        System.out.println("Complaint ID: "+c.complaintID);
        System.out.println("Status: "+c.status);
        System.out.println("Progress: "+c.progress+"%");
    }
}