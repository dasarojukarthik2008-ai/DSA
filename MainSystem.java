import java.util.*;

public class MainSystem {

    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);

        while(true){
            System.out.println();
            System.out.println("\n1 Register");
            System.out.println("2 Login");
            System.out.println("3 Exit");

            int choice=sc.nextInt();
            sc.nextLine();

            if(choice==1){

                register.registerUser(sc);
            }

            else if(choice==2){

                User u=login.loginUser(sc);

                if(u==null)
                    continue;

                if(u.role.equals("public"))
                    citizenMenu(sc);

                else
                    govtMenu(sc);
            }

            else{

                sc.close();
                System.exit(0);
            }
        }
    }

    static void citizenMenu(Scanner sc){

        while(true){

            System.out.println("\n1 Submit Complaint");
            System.out.println("2 Track Complaint");
            System.out.println("3 View All Complaints");
            System.out.println("4 Logout");

            int ch=sc.nextInt();
            sc.nextLine();

            switch(ch){

                case 1: problems.addComplaint(sc); break;
                case 2: trackcomplaint.trackComplaint(sc); break;
                case 3: problems.viewAllComplaints(); break;
                case 4: return;
            }
        }
    }

    static void govtMenu(Scanner sc){

        while(true){

            System.out.println("\n1 View Complaints");
            System.out.println("2 Update Complaint");
            System.out.println("3 Sort Complaints");
            System.out.println("4 Logout");

            int ch=sc.nextInt();
            sc.nextLine();

            switch(ch){

                case 1: problems.viewAllComplaints(); break;
                case 2: problems.updateComplaint(sc); break;
                case 3: problems.sortComplaints(); break;
                case 4: return;
            }
        }
    }
}