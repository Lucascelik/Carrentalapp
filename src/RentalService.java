import java.util.ArrayList;
import java.util.List;
public class RentalService {
    private MemberRegistry memberRegistry;
    private Fleet fleet;
    private List<Rental> rentals = new ArrayList<>();

    public RentalService(MemberRegistry memberRegistry,Fleet fleet,{
        this.memberRegistry = memberRegistry;
        this.fleet = fleet;
    }

    public Rental rentVehicle(int memberId, int vehicleId, int days){
        Member m = memberRegistry.findById(memberId);
        Vehicle vehicle = fleet.FindById(vehicleId);

        if (m == null || vehicle == || !vehicle.isAvailable()){
            return null;
        }

        PricePolicy policy = choosePolicy(m);
        double price = policy.calculatePrice(vehicle, days);

        vehicle.rentout();
        Rental r = new Rental(m, vehicle, days, price);
        rentals.add(r);
        m.addRental(r);
        return r;
    }

    private PricePolicy choosePolicy(Member m) {
        if ("business" .equalsIgnoreCase(m.getMemberType())) {
            return new BusinessPricePolicy();
        } else {
            return new StandardPricePolicy();
        }
    }
    public boolean returnVehicle(int memberId, int vehicleId) {
        return rentals.stream()
                .filter(Rental::isActive)
                .filter(r -> r.getMember().getId() == memberId &&
                        r.getVehicle().getId() == vehicleId)
                .findFirst()
                .map(r -> {
                    r.close();
                    return true;
                })
                .orElse(false);

    }
    public List<Rental> getAllRentals() {
        return rentals;

    }
    public double getTotalIncome() {
        return rentals.stream()
                .mapToDouble(Rental::getPrice)
                .sum();
    }
}
