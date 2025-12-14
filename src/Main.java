import javafx.application.Application;
import javafx.scene.control.TextArea;
import javafx.scene.layout.Border;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
import javafx.geometry.Pos;

import java.util.Locale;
import java.util.Optional;


public class Main extends Application {

    private MemberRegistry memberRegistry;
    private Fleet fleet;
    private RentalService rentalService;

    private TextArea outputArea;

    private int nextMemberId = 1;
    private int nextVehicleId = 1;

    @Override
    public void start(Stage primaryStage) {
        memberRegistry = new MemberRegistry();
        fleet = new Fleet();
        rentalService = new RentalService(memberRegistry, fleet);

        seedData();

        Label title = new Label("Biluthyrning");
        title.setStyle("-fx-font-size: 24px -fx-font-weight: bold;");

        outputArea = new TextArea();
        outputArea.setEditable(false);
        outputArea.setWrapText(true);
        outputArea.setPrefRowCount(15);
        outputArea.setText("Välkommen till LucasBilar!\n" + "Vad behöver du hjälp med idag?\n\n");

        Button btnAddMember = new Button("1. Lägg till medlem");
        btnAddMember.setMaxWidth(Double.MAX_VALUE);
        btnAddMember.setOnAction(e -> handleAddMember());

        Button btnShowMembers = new Button("2. Visa alla medlemmar");
        btnShowMembers.setMaxWidth(Double.MAX_VALUE);
        btnShowMembers.setOnAction(e -> handleShowMembers());

        Button btnAddVehicle = new Button("3. Lägg till bil");
        btnAddVehicle.setMaxWidth(Double.MAX_VALUE);
        btnAddVehicle.setOnAction(e->handleAddVehicle());

        Button btnShowVehicle = new Button("4. Visa alla bilar");
        btnShowVehicle.setMaxWidth(Double.MAX_VALUE);
        btnShowVehicle.setOnAction(e -> handleShowVehicles());

        Button btnRentVehicle = new Button("5. Hyr bil");
        btnRentVehicle.setMaxWidth(Double.MAX_VALUE);
        btnRentVehicle.setOnAction(e -> handleRentvehicles());

        Button btnReturnVehicles = new Button("6. Återlämna bil");
        btnReturnVehicles.setMaxWidth(Double.MAX_VALUE);
        btnReturnVehicles.setOnAction(e -> handleReturnVehicles());

        Button btnShowRentals = new Button("7. Visa alla hyror");
        btnShowRentals.setMaxWidth(Double.MAX_VALUE);
        btnShowRentals.setOnAction(e -> handleShowRentals());

        Button btnTotalIncome = new Button("8. Visa totala intäkter");
        btnTotalIncome.setMaxWidth(Double.MAX_VALUE);
        btnTotalIncome.setOnAction(e -> handleTotalIncome());

        Button btnClear = new Button("Rensa fönster");
        btnClear.setMaxWidth(Double.MAX_VALUE);
        btnClear.setOnAction(e -> outputArea.clear());

        VBox menuBox = new VBox(8,
                btnAddMember,
                btnShowMembers,
                btnAddVehicle,
                btnShowVehicle,
                btnRentVehicle,
                btnReturnVehicles,
                btnShowRentals,
                btnTotalIncome,
                btnClear);
        menuBox.setPadding(new Insets(10));
        menuBox.setPrefWidth(220);

        HBox topBox = new HBox(title);
        topBox.setAlignment(Pos.CENTER);
        topBox.setPadding(new Insets(10, 10, 5,10));

        BorderPane root = new BorderPane();
        root.setTop(topBox);
        root.setLeft(menuBox);
        root.setCenter(outputArea);
        BorderPane.setMargin(outputArea, new Insets(10));

        Scene scene = new Scene(root,900,500);
        primaryStage.setTitle("LucasBilarAB");
        primaryStage.setScene(scene);
        primaryStage.show();

    }

    private void seedData() {
        memberRegistry.addMember(new Member(1, "Liam Celik", "standard"));
        memberRegistry.addMember(new Member(2, "Wigellkoncernen AB", "business"));

        nextMemberId = 3;

        fleet.addVehicle(new EconomyCar(1, "Toyota", "Yaris", "Röd"));
        fleet.addVehicle(new EconomyCar(2, "Volkswagen", "Polo", "Vit"));
        fleet.addVehicle(new SuvCar(3, "Volvo", "XC60", "Svart"));
        fleet.addVehicle(new SuvCar(4, "BMW", "X3", "Blå"));

        nextVehicleId = 5;
    }

    private void handleAddMember() {
        String name = askForString("Ny medlem", "Ange namn:");
        if (name == null || name.isEmpty()) {
            return;
        }

        String type = askForString("Medlemstyp", "Ange medlemstyp (standard/bussines");
        if (type == null || type.isEmpty()) {
            return;
        }

        Member m = new Member(nextMemberId++,name, type.toLowerCase());
        memberRegistry.addMember(m);
        outputArea.appendText("Medlem tillagd: " + m + "\n");
    }

    private void handleShowMembers() {
        outputArea.appendText("Alla medlemmar:\n");
        for (Member m : memberRegistry.getAll()){
            outputArea.appendText(" – " + m + "\n");
        }
        outputArea.appendText("\n");
    }

    private void handleAddVehicle() {
        String brand = askForString("Ny bil", "Ange bilmärke:");
        if (brand == null || brand.isEmpty()) return;

        String model = askForString("Ny bil", "Ange modell:");
        if (model == null || model.isEmpty()) return;

        String color = askForString("Ny bil", "Ange färg:");
        if (color == null || color.isEmpty()) return;

        String type = askForString("Biltyp", "Ange bilty (Economy/SUV):");
        if (type == null || type.isEmpty()) return;

        Vehicle vehicle;
        if (type.equalsIgnoreCase("Economy")) {
            vehicle = new EconomyCar(nextVehicleId++, brand, model, color);
        } else if (type.equalsIgnoreCase("SUV")) {
            vehicle = new SuvCar(nextVehicleId++, brand, model, color);
        } else {
            outputArea.appendText("Ogiltig biltyp.\n");
            return;
        }

        fleet.addVehicle(vehicle);
        outputArea.appendText("Bil tillagd: " + vehicle + "\n");
    }

    private void handleShowVehicles() {
        outputArea.appendText("Alla bilar i flottan:\n");
        for (Vehicle v : fleet.getAll()) {
            outputArea.appendText(" — " + v + "\n");
        }
        outputArea.appendText("\n");

        outputArea.appendText("Lediga bilar:\n");
        for (Vehicle v : fleet.getAvailable()) {
            outputArea.appendText(" — " + v + "\n");
        }
        outputArea.appendText("\n");

    }

    private void handleRentvehicles() {
        Integer memberId = askForInt("Hyra bil", "Ange medlems-id:");
        if (memberId == null) return;

        Integer vehicleId = askForInt("Hyra bil", "Ange bil-id:");
        if (vehicleId == null) return;

        Integer days = askForInt("Hyra bil", "Ange antal dagar:");
        if (days == null) return;

        Rental rental = rentalService.rentVehicle(memberId, vehicleId, days);
        if (rental == null) {
            outputArea.appendText("Kunde inte skapa hyra. Kontrollera medlem, bil eller tilgänglighet.\n");
        } else {
            outputArea.appendText("Ny hyra skapad:\n" + rental + "\n\n");
        }
    }

    private void handleReturnVehicles(){
        Integer memberId = askForInt("Återlämna bil", "Ange medlems-id:");
        if (memberId == null) return;

        Integer vehicleId = askForInt("Åtelämna bil","Ange bil-id:");
        if (vehicleId == null) return;

        boolean ok = rentalService.returnVehicle(memberId,vehicleId);
        if (ok) {
            outputArea.appendText("Bil återlämnad.\n");
        } else {
            outputArea.appendText("Ingen aktiv hyra hittades för angivet medlems-id och bil-id.\n");
        }
    }

    private void handleShowRentals() {
        outputArea.appendText("Alla hyror:\n");
        for (Rental r : rentalService.getAllRentals()){
            outputArea.appendText(" — " + r + "\n");
        }
        outputArea.appendText("\n");
    }

    private void handleTotalIncome() {
        double income = rentalService.getTotalIncome();
        outputArea.appendText("Totala intäkter:" + income + "kr\n\n");
    }

    private String askForString(String title, String question) {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle(title);
        dialog.setHeaderText(null);
        dialog.setContentText(question);

        Optional<String> result = dialog.showAndWait();
        return result.orElse(null);
    }

    private Integer askForInt(String title, String question){
        while(true) {
            String s = askForString(title, question);
            if (s == null){
                return null;
            }
            try {
                return Integer.parseInt(s.trim());
            } catch (NumberFormatException e) {
                question = question + "(Skriv ett heltal)";
            }
        }
    }

    public static void main(String[] args) {
        launch(args);
    }

}
