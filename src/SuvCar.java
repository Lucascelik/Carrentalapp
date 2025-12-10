public class SuvCar extends Vehicle{
    public SuvCar(int id, String brand, String model, String color) {
        super(id, brand, model, color);
    }

    @Override
    public String getVehicleType() {
        return "SUV";
    }
}
