public class Rental {
    private Member member;
    private Vehicle vehicle;
    private int days;
    private double price;
    private boolean active;

    public Rental(Member member, Vehicle vehicle, int days, double price) {
        this.member = member;
        this.vehicle = vehicle;
        this.days = days;
        this.price = price;
        this.active = active;

    }

    public Member getMember() { return member; }
    public Vehicle getVehicle() { return vehicle; }
    public int getDays() { return days; }
    public double getPrice() {return price;}
    public boolean isActive() { return active;}

    public void close() {
        this.active = false;
        vehicle.returnVehicle();
    }

    @Override
    public String tostring() {
        return "Hyra: " + vehicle.getBrand() + " " + vehicle.getModel() + " (" +vehicle.getColor() +")" + " till " + member.getName() + " i " + days + " dagar, pris: " + price + " kr" + (active ? "(AKTIV)" : " (avslutad)");

    }
}
