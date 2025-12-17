import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.Optional;

public class Main extends Application {

    private MemberRegistry memberRegistry;
    private MembershipService membershipService;
    private Fleet fleet;
    private RentalService rentalService;

    private TextArea outputArea;
    private ListView<String> listView; // uppfyller ListView-kravet

    private int nextMemberId = 1;
    private int nextVehicleId = 1;

    @Override
    public void start(Stage primaryStage) {
        memberRegistry = new MemberRegistry();
        membershipService = new MembershipService(memberRegistry);

        fleet = new Fleet();
        rentalService = new RentalService(memberRegistry, fleet);

        loadDataFromFiles();

        Label title = new Label("Biluthyrning");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        outputArea = new TextArea();
        outputArea.setEditable(false);
        outputArea.setWrapText(true);
        outputArea.setPrefRowCount(14);

        listView = new ListView<>();
        listView.setPrefHeight(180);

        Button btnAddMember = new Button("1. Lägg till medlem");
        btnAddMember.setMaxWidth(Double.MAX_VALUE);
        btnAddMember.setOnAction(e -> handleAddMember());

        Button btnFindMember = new Button("2. Sök medlem (ID)");
        btnFindMember.setMaxWidth(Double.MAX_VALUE);
        btnFindMember.setOnAction(e -> handleFindMember());

        Button btnUpdateMember = new Button("3. Ändra medlem");
        btnUpdateMember.setMaxWidth(Double.MAX_VALUE);
        btnUpdateMember.setOnAction(e -> handleUpdateMember());

        Button btnShowMembers = new Button("4. Visa alla medlemmar");
        btnShowMembers.setMaxWidth(Double.MAX_VALUE);
        btnShowMembers.setOnAction(e -> handleShowMembers());

        Button btnAddVehicle = new Button("5. Lägg till bil");
        btnAddVehicle.setMaxWidth(Double.MAX_VALUE);
        btnAddVehicle.setOnAction(e -> handleAddVehicle());

        Button btnUpdateVehicle = new Button("6. Ändra bil (färg)");
        btnUpdateVehicle.setMaxWidth(Double.MAX_VALUE);
        btnUpdateVehicle.setOnAction(e -> handleUpdateVehicle());

        Button btnShowVehicles = new Button("7. Visa alla bilar + lediga");
        btnShowVehicles.setMaxWidth(Double.MAX_VALUE);
        btnShowVehicles.setOnAction(e -> handleShowVehicles());

        Button btnFilterSUV = new Button("8. Filtrera: visa SUV");
        btnFilterSUV.setMaxWidth(Double.MAX_VALUE);
        btnFilterSUV.setOnAction(e -> handleShowOnlySUV());

        Button btnRentVehicle = new Button("9. Hyr bil");
        btnRentVehicle.setMaxWidth(Double.MAX_VALUE);
        btnRentVehicle.setOnAction(e -> handleRentVehicles());

        Button btnReturnVehicle = new Button("10. Återlämna bil");
        btnReturnVehicle.setMaxWidth(Double.MAX_VALUE);
        btnReturnVehicle.setOnAction(e -> handleReturnVehicles());

        Button btnShowRentals = new Button("11. Visa alla hyror");
        btnShowRentals.setMaxWidth(Double.MAX_VALUE);
        btnShowRentals.setOnAction(e -> handleShowRentals());

        Button btnTotalIncome = new Button("12. Visa totala intäkter");
        btnTotalIncome.setMaxWidth(Double.MAX_VALUE);
        btnTotalIncome.setOnAction(e -> handleTotalIncome());

        Button btnClear = new Button("Rensa fönster");
        btnClear.setMaxWidth(Double.MAX_VALUE);
        btnClear.setOnAction(e -> {
            outputArea.clear();
            listView.getItems().clear();
        });

        VBox menuBox = new VBox(8,
                btnAddMember,
                btnFindMember,
                btnUpdateMember,
                btnShowMembers,
                new Separator(),
                btnAddVehicle,
                btnUpdateVehicle,
                btnShowVehicles,
                btnFilterSUV,
                new Separator(),
                btnRentVehicle,
                btnReturnVehicle,
                btnShowRentals,
                btnTotalIncome,
                btnClear
        );
        menuBox.setPadding(new Insets(10));
        menuBox.setPrefWidth(250);

        HBox topBox = new HBox(title);
        topBox.setAlignment(Pos.CENTER);
        topBox.setPadding(new Insets(10, 10, 5, 10));

        VBox centerBox = new VBox(8,
                new Label("(presentation):"),
                listView,
                new Label("Logg:"),
                outputArea
        );
        centerBox.setPadding(new Insets(10));

        BorderPane root = new BorderPane();
        root.setTop(topBox);
        root.setLeft(menuBox);
        root.setCenter(centerBox);

        Scene scene = new Scene(root, 980, 650);
        primaryStage.setTitle("LucasBilarAB");
        primaryStage.setScene(scene);
        primaryStage.show();

        outputArea.appendText("Välkommen!\n");
        outputArea.appendText("LucasbilarABdatabas.\n\n");
        outputArea.appendText("Inlästa medlemmar: " + membershipService.getAll().size() + "\n");
        outputArea.appendText("Inlästa bilar: " + fleet.getAll().size() + "\n\n");
    }

    private void loadDataFromFiles() {
        membershipService.loadFromFile("src/members.txt");
        fleet.loadFromFile("src/inventory.txt");

        nextMemberId = memberRegistry.getAll().stream()
                .mapToInt(Member::getId)
                .max()
                .orElse(0) + 1;

        nextVehicleId = fleet.getAll().stream()
                .mapToInt(Vehicle::getId)
                .max()
                .orElse(0) + 1;
    }


    private void handleAddMember() {
        String name = askForString("Ny medlem", "Ange namn:");
        if (name == null || name.trim().isEmpty()) return;

        String type = askForString("Medlemstyp", "Ange medlemstyp (standard/business):");
        if (type == null || type.trim().isEmpty()) return;

        Member m = new Member(nextMemberId++, name.trim(), type.trim().toLowerCase());
        membershipService.addMember(m);

        outputArea.appendText("Medlem tillagd: " + m + "\n\n");
    }

    private void handleFindMember() {
        Integer id = askForInt("Sök medlem", "Ange medlems-id:");
        if (id == null) return;

        Member m = membershipService.findById(id);
        if (m == null) {
            outputArea.appendText("Ingen medlem med id " + id + "\n\n");
            listView.getItems().setAll("Ingen medlem hittades");
        } else {
            outputArea.appendText("Hittade: " + m + "\n\n");
            listView.getItems().setAll(m.toString());
        }
    }

    private void handleUpdateMember() {
        Integer id = askForInt("Ändra medlem", "Ange medlems-id:");
        if (id == null) return;

        Member m = membershipService.findById(id);
        if (m == null) {
            outputArea.appendText("Ingen medlem med id " + id + "\n\n");
            return;
        }

        String newName = askForString("Ändra medlem", "Nytt namn (tomt = oförändrat):");
        if (newName != null && !newName.trim().isEmpty()) m.setName(newName.trim());

        String newType = askForString("Ändra medlem", "Ny typ (standard/business, tomt = oförändrat):");
        if (newType != null && !newType.trim().isEmpty()) m.setMemberType(newType.trim().toLowerCase());

        outputArea.appendText("Uppdaterad: " + m + "\n\n");
        listView.getItems().setAll(m.toString());
    }

    private void handleShowMembers() {
        outputArea.appendText("Alla medlemmar:\n");
        listView.getItems().clear();

        for (Member m : membershipService.getAll()) {
            outputArea.appendText(" – " + m + "\n");
            listView.getItems().add(m.toString());
        }
        outputArea.appendText("\n");
    }


    private void handleAddVehicle() {
        String brand = askForString("Ny bil", "Ange bilmärke:");
        if (brand == null || brand.trim().isEmpty()) return;

        String model = askForString("Ny bil", "Ange modell:");
        if (model == null || model.trim().isEmpty()) return;

        String color = askForString("Ny bil", "Ange färg:");
        if (color == null || color.trim().isEmpty()) return;

        String type = askForString("Biltyp", "Ange biltyp (ECONOMY/SUV):");
        if (type == null || type.trim().isEmpty()) return;

        Vehicle vehicle;
        if (type.equalsIgnoreCase("ECONOMY")) {
            vehicle = new EconomyCar(nextVehicleId++, brand.trim(), model.trim(), color.trim());
        } else if (type.equalsIgnoreCase("SUV")) {
            vehicle = new SuvCar(nextVehicleId++, brand.trim(), model.trim(), color.trim());
        } else {
            outputArea.appendText("Ogiltig biltyp. Skriv ECONOMY eller SUV.\n\n");
            return;
        }

        fleet.addVehicle(vehicle);
        outputArea.appendText("Bil tillagd: " + vehicle + "\n\n");
        listView.getItems().setAll(vehicle.toString());
    }

    private void handleUpdateVehicle() {
        Integer id = askForInt("Ändra bil", "Ange bil-id:");
        if (id == null) return;

        Vehicle v = fleet.FindById(id);
        if (v == null) {
            outputArea.appendText("Ingen bil med id " + id + "\n\n");
            return;
        }

        String newColor = askForString("Ändra bil", "Ny färg (tomt = oförändrat):");
        if (newColor != null && !newColor.trim().isEmpty()) v.setColor(newColor.trim());

        outputArea.appendText("Uppdaterad bil: " + v + "\n\n");
        listView.getItems().setAll(v.toString());
    }

    private void handleShowVehicles() {
        outputArea.appendText("Alla bilar i flottan:\n");
        listView.getItems().clear();

        for (Vehicle v : fleet.getAll()) {
            outputArea.appendText(" — " + v + "\n");
            listView.getItems().add(v.toString());
        }
        outputArea.appendText("\n");

        outputArea.appendText("Lediga bilar:\n");
        for (Vehicle v : fleet.getAvailable()) {
            outputArea.appendText(" — " + v + "\n");
        }
        outputArea.appendText("\n");
    }

    private void handleShowOnlySUV() {
        outputArea.appendText("SUV-bilar (filter):\n");
        listView.getItems().clear();

        for (Vehicle v : fleet.getAll()) {
            if (v instanceof SuvCar) {
                outputArea.appendText(" — " + v + "\n");
                listView.getItems().add(v.toString());
            }
        }
        outputArea.appendText("\n");
    }


    private void handleRentVehicles() {
        Integer memberId = askForInt("Hyra bil", "Ange medlems-id:");
        if (memberId == null) return;

        Integer vehicleId = askForInt("Hyra bil", "Ange bil-id:");
        if (vehicleId == null) return;

        Integer days = askForInt("Hyra bil", "Ange antal dagar:");
        if (days == null) return;

        Rental rental = rentalService.rentVehicle(memberId, vehicleId, days);
        if (rental == null) {
            outputArea.appendText("Kunde inte skapa hyra. Kontrollera medlem, bil eller tillgänglighet.\n\n");
        } else {
            outputArea.appendText("Ny hyra skapad:\n" + rental + "\n\n");
        }
    }

    private void handleReturnVehicles() {
        Integer memberId = askForInt("Återlämna bil", "Ange medlems-id:");
        if (memberId == null) return;

        Integer vehicleId = askForInt("Återlämna bil", "Ange bil-id:");
        if (vehicleId == null) return;

        boolean ok = rentalService.returnVehicle(memberId, vehicleId);
        if (ok) {
            outputArea.appendText("Bil återlämnad.\n\n");
        } else {
            outputArea.appendText("Ingen aktiv hyra hittades för angivet medlems-id och bil-id.\n\n");
        }
    }

    private void handleShowRentals() {
        outputArea.appendText("Alla hyror:\n");
        listView.getItems().clear();

        for (Rental r : rentalService.getAllRentals()) {
            outputArea.appendText(" — " + r + "\n");
            listView.getItems().add(r.toString());
        }
        outputArea.appendText("\n");
    }

    private void handleTotalIncome() {
        double income = rentalService.getTotalIncome();
        outputArea.appendText("Totala intäkter: " + income + " kr\n\n");
        listView.getItems().setAll("Totala intäkter: " + income + " kr");
    }


    private String askForString(String title, String question) {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle(title);
        dialog.setHeaderText(null);
        dialog.setContentText(question);

        Optional<String> result = dialog.showAndWait();
        return result.orElse(null);
    }

    private Integer askForInt(String title, String question) {
        String q = question;
        while (true) {
            String s = askForString(title, q);
            if (s == null) return null;
            try {
                return Integer.parseInt(s.trim());
            } catch (NumberFormatException e) {
                q = question + " (Skriv ett heltal)";
            }
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
