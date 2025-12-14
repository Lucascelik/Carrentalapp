

import java.util.ArrayList;
import java.util.List;

public class RentalService {
    private MemberRegistry memberRegistry;
    private Fleet fleet;
    private List<Rental> rentals = new ArrayList<>();

    public RentalService(MemberRegistry memberRegistry, Fleet fleet) {
        this.memberRegistry = memberRegistry;
        this.fleet = fleet;
    }

    public Rental rentVehicle(int memberId, int vehicleId, int days) {
        Member m = memberRegistry.findById(memberId);
        Vehicle vehicle = fleet.FindById(vehicleId);

        if (m == null || vehicle == null || !vehicle.isAvailable()) {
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
        if ("business".equalsIgnoreCase(m.getMemberType())) {
            return new BusinessPricePolicy();
        } else {
            return new StandardPricePolicy();
        }
    }

    public boolean returnVehicle(int memberId, int vehicleId) {
        for (Rental r : rentals) {
            if (r.isActive()
                    && r.getMember().getId() == memberId
                    && r.getVehicle().getId() == vehicleId) {
                r.close();
                return true;
            }
        }
        return false;
    }

    public List<Rental> getAllRentals() {
        return rentals;
    }

    public double getTotalIncome() {
        double sum = 0;
        for (Rental r : rentals) {
            sum += r.getPrice();
        }
        return sum;
    }
}
