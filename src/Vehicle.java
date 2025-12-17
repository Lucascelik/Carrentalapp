public abstract class Vehicle {
    private int id;
    private String brand;
    private String model;
    private String color;
    private boolean available = true;

    public Vehicle(int id, String brand, String model, String color){
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.color = color;
    }

    public int getId() { return id; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public String getColor() { return color; }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean isAvailable() { return available; }

    public void rentout() {
        this.available = false;
    }

    public void returnVehicle() {
        this.available = true;
    }

    public abstract String getVehicleType();

    @Override
    public String toString() {
        return id + ":" + brand + " " + model + " (" + color + ") [" + getVehicleType() + "] "
                + (available ? "LEDIG" : "UTHYRD");
    }
}
