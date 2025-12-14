public class BusinessPricePolicy implements PricePolicy {

    @Override
    public double calculatePrice(Vehicle vehicle, int days) {
        return 350 * days;
    }
}
