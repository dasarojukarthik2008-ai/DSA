import java.io.Serializable;

public class Complaint implements Serializable {

    String complaintID;
    String userID;
    String category;
    String area;
    String city;
    String problem;

    String status;
    int progress;

    public Complaint(String complaintID,String userID,
                     String category,String area,
                     String city,String problem){

        this.complaintID=complaintID;
        this.userID=userID;
        this.category=category;
        this.area=area;
        this.city=city;
        this.problem=problem;

        this.status="Submitted";
        this.progress=0;
    }

    public String toString(){

        return complaintID+" | "+category+" | "+status+" | "+progress+"%";
    }
}