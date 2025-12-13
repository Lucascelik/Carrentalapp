public class StandardPricePolicy implements PricePolicy {
    @Override
    public double calculatePrice(Vehicle vehicle,int days) {
        return 400 * days;
    }
}
