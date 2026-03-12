import java.util.*;

public class register {

    static LinkedList<User> users = DataStore.loadUsers();

    static int idCounter;

    static {
        idCounter = 1000;

        if(!users.isEmpty()){

            for(User u : users){

                String num = u.userID.replace("USR-","");
                int id = Integer.parseInt(num);

                if(id > idCounter)
                    idCounter = id;
            }
        }
    }

    static String generateUserID(){

        idCounter++;
        return "USR-" + idCounter;
    }

    public static void registerUser(Scanner sc){

        System.out.println("\n--- USER REGISTRATION ---");

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        System.out.print("Enter Role(public/govt): ");
        String role = sc.nextLine();

        String id = generateUserID();

        User u = new User(id,name,password,role);

        users.add(u);

        DataStore.saveUsers(users);

        System.out.println("Registered Successfully");
        System.out.println("User ID: " + id);
    }

    // MERGE SORT ENTRY METHOD
    public static void sortUsers(){

        ArrayList<User> list = new ArrayList<>(users);

        mergeSort(list,0,list.size()-1);

        System.out.println("\n--- Sorted Users (Merge Sort) ---");

        for(User u:list){
            System.out.println(u.userID+" | "+u.name);
        }
    }

    // MERGE SORT
    static void mergeSort(ArrayList<User> list,int left,int right){

        if(left<right){

            int mid=(left+right)/2;

            mergeSort(list,left,mid);
            mergeSort(list,mid+1,right);

            merge(list,left,mid,right);
        }
    }

    static void merge(ArrayList<User> list,int left,int mid,int right){

        int n1 = mid-left+1;
        int n2 = right-mid;

        User[] L = new User[n1];
        User[] R = new User[n2];

        for(int i=0;i<n1;i++)
            L[i]=list.get(left+i);

        for(int j=0;j<n2;j++)
            R[j]=list.get(mid+1+j);

        int i=0,j=0,k=left;

        while(i<n1 && j<n2){

            if(L[i].userID.compareTo(R[j].userID)<=0){

                list.set(k,L[i]);
                i++;
            }
            else{

                list.set(k,R[j]);
                j++;
            }

            k++;
        }

        while(i<n1){

            list.set(k,L[i]);
            i++;
            k++;
        }

        while(j<n2){

            list.set(k,R[j]);
            j++;
            k++;
        }
    }

    public static void displayUsers(){

        for(User u : users)
            System.out.println(u.userID + " " + u.name);
    }
}