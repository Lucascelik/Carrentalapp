import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Fleet {
    private List<Vehicle> vehicles = new ArrayList<>();

    public void addVehicle(Vehicle v) {
        vehicles.add(v);
    }

    public Vehicle FindById(int id) {
        return vehicles.stream()
                .filter(v -> v.getId() == id)
                .findFirst()
                .orElse(null);

    }

    public List<Vehicle> getAll() {
        return vehicles;
    }

    public List<Vehicle> getAvailable() {
        return vehicles.stream()
                .filter(Vehicle::isAvailable)
                .collect(Collectors.toList());
    }

    public void loadFromFile(String filename) {
        vehicles.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            br.lines()
                    .filter(line -> !line.isEmpty() && !line.trim().startsWith("#"))
                    .forEach(line -> {
                        String[] p = line.split(";");
                        if (p.length >= 5) {
                            int id = Integer.parseInt(p[0].trim());
                            String type = p[1].trim();
                            String brand = p[2].trim();
                            String model = p[3].trim();
                            String color = p[4].trim();

                            Vehicle vehicle;
                            if (type.equalsIgnoreCase("ECONOMY")) {
                                vehicle = new EconomyCar(id, brand, model, color);
                            } else {
                                vehicle = new SuvCar(id, brand, model, color);
                            }
                            addVehicle(vehicle);
                        }
                    });
        } catch (IOException e){
            System.out.println("Kunde inte läsa inventory-fil '" + filename + "': " + e.getMessage());
        }
    }

}
