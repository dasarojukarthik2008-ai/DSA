import java.util.*;

public class problems {

    static HashMap<String,Complaint> complaintMap =
            DataStore.loadComplaints();

    static Queue<Complaint> complaintQueue = new LinkedList<>();

    static Stack<String> actionHistory = new Stack<>();

    static int complaintCounter;

    static {

        complaintCounter = 2000;

        if(!complaintMap.isEmpty()){

            for(Complaint c : complaintMap.values()){

                String num = c.complaintID.replace("CMP-","");
                int id = Integer.parseInt(num);

                if(id > complaintCounter)
                    complaintCounter = id;
            }
        }
    }

    static String generateComplaintID(){

        complaintCounter++;
        return "CMP-" + complaintCounter;
    }

    public static void addComplaint(Scanner sc){

    System.out.print("User ID: ");
    String userID=sc.nextLine();

    String[] categories={
            "Roads & Transport Infrastructure",
            "Drainage & Flood Management",
            "Water Supply & Distribution",
            "Electricity & Power Supply",
            "Sanitation & Waste Management",
            "Corruption & Misuse of Power",
            "Law & Order / Public Security",
            "Healthcare & Public Health",
            "Education & Skill Development",
            "Employment & Economic Distress",
            "Women, Child & Social Welfare",
            "Environment & Climate Risk",
            "Agriculture & Rural Livelihood",
            "National Infrastructure & Transport",
            "Digital Governance & Public Services"
    };

    System.out.println("\nSelect Complaint Category:");

    for(int i=0;i<categories.length;i++){
        System.out.println((i+1)+". "+categories[i]);
    }

    System.out.print("Enter category number: ");
    int choice=sc.nextInt();
    sc.nextLine();

    if(choice<1 || choice>categories.length){
        System.out.println("Invalid category selection");
        return;
    }

    String category=categories[choice-1];

    System.out.print("Enter Area/Region: ");
    String area=sc.nextLine();

    System.out.print("Enter City/District: ");
    String city=sc.nextLine();

    System.out.print("Describe the Problem: ");
    String problem=sc.nextLine();

    String id=generateComplaintID();

    Complaint c=new Complaint(id,userID,category,area,city,problem);

    complaintMap.put(id,c);
    complaintQueue.add(c);

    actionHistory.push("Complaint Submitted: "+id);

    DataStore.saveComplaints(complaintMap);

    System.out.println("\nComplaint Submitted Successfully!");
    System.out.println("Complaint ID: "+id);
}

    public static void viewAllComplaints(){

        if(complaintMap.isEmpty()){
            System.out.println("No complaints found");
            return;
        }

        for(Complaint c : complaintMap.values()){

            System.out.println("Complaint ID : "+c.complaintID);
            System.out.println("User ID      : "+c.userID);
            System.out.println("Problem      : "+c.problem);
            System.out.println("Status       : "+c.status);
            System.out.println("Progress     : "+c.progress+"%");
            System.out.println("---------------------------");
        }
    }

    // BUBBLE SORT
    public static void sortComplaints(){

        ArrayList<Complaint> list =
                new ArrayList<>(complaintMap.values());

        for(int i=0;i<list.size()-1;i++){

            for(int j=0;j<list.size()-i-1;j++){

                if(list.get(j).progress >
                        list.get(j+1).progress){

                    Complaint temp = list.get(j);
                    list.set(j,list.get(j+1));
                    list.set(j+1,temp);
                }
            }
        }

        for(Complaint c:list)
            System.out.println(c);
    }

    // BINARY SEARCH
    public static void binarySearchComplaint(String id){

        ArrayList<String> ids =
                new ArrayList<>(complaintMap.keySet());

        Collections.sort(ids);

        int low=0;
        int high=ids.size()-1;

        while(low<=high){

            int mid=(low+high)/2;

            int res=id.compareTo(ids.get(mid));

            if(res==0){

                System.out.println("Complaint Found:");
                System.out.println(complaintMap.get(ids.get(mid)));
                return;
            }

            else if(res>0)
                low=mid+1;

            else
                high=mid-1;
        }

        System.out.println("Complaint not found");
    }

    public static void updateComplaint(Scanner sc){

        System.out.print("Complaint ID: ");
        String id=sc.nextLine();

        Complaint c=complaintMap.get(id);

        if(c==null){
            System.out.println("Not Found");
            return;
        }

        System.out.print("Progress %: ");
        int p=sc.nextInt();
        sc.nextLine();

        c.progress=p;

        if(p==100)
            c.status="Resolved";
        else
            c.status="In Progress";

        actionHistory.push("Complaint Updated: "+id);

        DataStore.saveComplaints(complaintMap);

        System.out.println("Updated Successfully");
    }
}