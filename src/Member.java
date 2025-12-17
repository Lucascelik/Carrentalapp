import java.util.ArrayList;
import java.util.List;


public class Member {
    private int id;
    private String name;
    private String memberType;
    private List<Rental> rentalHistory = new ArrayList<>();

    public Member(int id, String name, String memberType){
        this.id = id;
        this.name = name;
        this.memberType = memberType;
    }

    public int getId(){
        return id;
    }

    public String getName() {
        return name;
    }

    public String getMemberType() {
        return memberType;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMemberType(String memberType) {
        this.memberType = memberType;
    }

    public void addRental(Rental r) {
        rentalHistory.add(r);
    }

    public List<Rental> getRentalHistory() {
        return rentalHistory;
    }

    @Override
    public String toString() {
        return id + ": " + name + " (" + memberType + ")";
    }
}
