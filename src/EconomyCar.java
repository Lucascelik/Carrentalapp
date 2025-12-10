public class EconomyCar extends Vehicle{
    public EconomyCar(int id, String brand, String model, String color){

        super(id, brand, model, color);

}

@Override
public String getVehicleType() {
    return "Economy";
    }


}