import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.scene.text.FontWeight;

public class ElectricityBillingSystem extends Application {
    // Procedural arrays
    String[] CustomerNames = {"Filzah", "Meer", "Yusha", "Neha", "Shams"};
    int[] MeterNumbers = {2345, 3456, 4567, 5678, 6789};
    double[] unitConsumed = {120.0, 90.0, 85.0, 65.0, 150};

    @Override
    public void start(Stage stage) {
        // Title and logo
        Image icon = new Image("icon.jpg");
        stage.getIcons().add(icon);

        ImageView logo = new ImageView(icon);
        logo.setFitHeight(60); // Increased size
        logo.setFitWidth(60);

        Label title = new Label("Electricity Billing System ⚡");
        title.setFont(Font.font("SansSerif", FontWeight.EXTRA_BOLD, 28));
        title.setTextFill(Color.web("#0B3D91")); // Deep blue for premium look

        HBox titleBar = new HBox(20, logo, title);
        titleBar.setAlignment(Pos.CENTER_LEFT);
        titleBar.setPadding(new Insets(15));
        titleBar.setStyle("-fx-background-color: #e6f2ff; -fx-border-color: #0B3D91; -fx-border-width: 2; -fx-border-radius: 12;");

        // Input fields
        TextField tfName = new TextField();
        tfName.setPromptText("Customer Name");
        tfName.setStyle("-fx-background-color: #ffffff; -fx-text-fill: #333333; "
                + "-fx-prompt-text-fill: #777777; -fx-border-color: #151b54; "
                + "-fx-border-radius: 6; -fx-background-radius: 6;");

        TextField tfMeter = new TextField();
        tfMeter.setPromptText("Meter No.");
        tfMeter.setStyle("-fx-background-color: #ffffff; -fx-text-fill: #333333; "
                + "-fx-prompt-text-fill: #777777; -fx-border-color: #151b54; "
                + "-fx-border-radius: 6; -fx-background-radius: 6;");

        Label lblCustomer = new Label("Customer Name");
        lblCustomer.setFont(Font.font("SansSerif", javafx.scene.text.FontWeight.BOLD, 14));
        lblCustomer.setTextFill(Color.web("#151b54"));

        Label lblMeter = new Label("Meter No.");
        lblMeter.setFont(Font.font("SansSerif", javafx.scene.text.FontWeight.BOLD, 14));
        lblMeter.setTextFill(Color.web("#151b54"));

        VBox form = new VBox(12, lblCustomer, tfName, lblMeter, tfMeter);
        form.setPadding(new Insets(10));

        // Buttons
        Button btnGenerate = new Button("Generate Bill");
        Button btnReport = new Button("View Payments Report");

        String btnStyle = "-fx-background-color: #151b54; -fx-text-fill: WHITE; -fx-font-weight: bold; "
                + "-fx-background-radius: 8; -fx-padding: 8 16;";
        String btnHover = "-fx-background-color: #ffffff; -fx-text-fill: #333333; -fx-font-weight: bold; "
                + "-fx-border-color: #151b54; -fx-border-width: 2; "
                + "-fx-background-radius: 8; -fx-padding: 8 16;";

        btnGenerate.setStyle(btnStyle);
        btnReport.setStyle(btnStyle);

        btnGenerate.setOnMouseEntered(e -> btnGenerate.setStyle(btnHover));
        btnGenerate.setOnMouseExited(e -> btnGenerate.setStyle(btnStyle));
        btnReport.setOnMouseEntered(e -> btnReport.setStyle(btnHover));
        btnReport.setOnMouseExited(e -> btnReport.setStyle(btnStyle));

        HBox buttons = new HBox(15, btnGenerate, btnReport);
        buttons.setAlignment(Pos.CENTER);

        //footer
        Label footer = new Label("Powered by FYM Billing System");
        footer.setFont(Font.font("SansSerif", FontWeight.SEMI_BOLD, 12));
        footer.setTextFill(Color.web("#555555"));
        footer.setAlignment(Pos.CENTER);
        footer.setPadding(new Insets(10, 0, 0, 0)); // spacing above footer

        // Main page layout
        VBox layout = new VBox(20, titleBar, form, buttons, footer);
        layout.setPadding(new Insets(25));
        layout.setAlignment(Pos.TOP_CENTER);
        layout.setStyle("-fx-background-color: #ffffff; -fx-border-color: #0B3D91; " + "-fx-border-width: 4; -fx-border-radius: 12; -fx-effect: dropShadow(gaussian, #888888, 10, 0.5, 0, 2);");

        StackPane root = new StackPane(layout);
        root.setStyle("-fx-background-color: white;");

        Scene scene = new Scene(root, 600, 550);
        stage.setTitle("Electricity Billing System"); 
        stage.setScene(scene);
        stage.show();

        //report button
        btnReport.setOnAction(e -> {

            ImageView logoReport = new ImageView(new Image("icon.jpg")); // same logo
            logoReport.setFitHeight(60);
            logoReport.setFitWidth(60);

            Label reportTitle = new Label("Payments Report ⚡");
            reportTitle.setFont(Font.font("SansSerif", FontWeight.EXTRA_BOLD, 28));
            reportTitle.setTextFill(Color.web("#0B3D91"));

            HBox reportHeader = new HBox(15, logoReport, reportTitle);
            reportHeader.setAlignment(Pos.CENTER_LEFT);
            reportHeader.setPadding(new Insets(10));
            reportHeader.setStyle("-fx-background-color: #e6f2ff; -fx-border-color: #0B3D91; "
                    + "-fx-border-width: 2; -fx-border-radius: 10;");

            // Table setup
            TableView<String[]> table = new TableView<>();
            table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
            table.setPrefHeight(200);

            TableColumn<String[], String> colName = new TableColumn<>("Customer Name");
            TableColumn<String[], String> colMeter = new TableColumn<>("Meter No.");
            TableColumn<String[], String> colUnits = new TableColumn<>("Units");
            TableColumn<String[], String> colAmount = new TableColumn<>("Amount");

            colName.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue()[0]));
            colMeter.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue()[1]));
            colUnits.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue()[2]));
            colAmount.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue()[3]));

            table.getColumns().add(colName);
            table.getColumns().add(colMeter);
            table.getColumns().add(colUnits);
            table.getColumns().add(colAmount);

            // Auto-generate rows from your arrays
            for (int i = 0; i < CustomerNames.length; i++) {
                double baseBill = calculateBill((int) unitConsumed[i]);
                double taxes = calculateTaxes(baseBill, (int) unitConsumed[i]);
                double netPayable = baseBill + taxes;

                table.getItems().add(new String[]{
                        CustomerNames[i],
                        String.valueOf(MeterNumbers[i]),
                        String.valueOf((int) unitConsumed[i]),
                        String.format("%.2f", netPayable)
                });
            }
            // Close button
            Button btnClose = new Button("Close");
            btnClose.setStyle("-fx-background-color: #28a745; -fx-text-fill: white; -fx-font-weight: bold;");
            btnClose.setOnAction(ev -> layout.getChildren().setAll(titleBar, form, buttons));

            VBox reportBox = new VBox(15, reportHeader, table, btnClose);
            reportBox.setAlignment(Pos.CENTER);
            reportBox.setPadding(new Insets(20));
            reportBox.setStyle("-fx-background-color: #ffffff; -fx-border-color: #151b54; "
                    + "-fx-border-width: 3; -fx-border-radius: 12;");

            StackPane reportCard = new StackPane(reportBox);
            reportCard.setStyle("-fx-background-color: #ffcc66;"); // orange background

            layout.getChildren().setAll(reportCard);
        });

        // Generate Bill logic
        btnGenerate.setOnAction(e -> {
            String nameInput = tfName.getText().trim();
            String meterInput = tfMeter.getText().trim();

            if (nameInput.isEmpty() || meterInput.isEmpty()) {
                showAlert("Missing Input", "Please enter both Customer Name and Meter Number.");
                return;
            }

            try {
                int inputMeter = Integer.parseInt(meterInput);
                boolean found = false;

                for (int i = 0; i < CustomerNames.length; i++) {
                    if (CustomerNames[i].equalsIgnoreCase(nameInput) && inputMeter == MeterNumbers[i]) {
                        found = true;

                        double units = unitConsumed[i];
                        double baseBill = calculateBill((int) units);
                        double taxes = calculateTaxes(baseBill, (int) units);
                        double netPayable = baseBill + taxes;

                        // Logo + Heading
                        ImageView logoBill = new ImageView(new Image("icon.jpg"));
                        logoBill.setFitHeight(60); // larger logo
                        logoBill.setFitWidth(60);

                        Label billTitle = new Label("Electricity Bill ⚡");
                        billTitle.setFont(Font.font("SansSerif", FontWeight.EXTRA_BOLD, 28));
                        billTitle.setTextFill(Color.web("#0B3D91")); // deep blue

                        HBox billHeader = new HBox(15, logoBill, billTitle);
                        billHeader.setAlignment(Pos.CENTER_LEFT);
                        billHeader.setPadding(new Insets(10));
                        billHeader.setStyle("-fx-background-color: #e6f2ff; -fx-border-color: #0B3D91; "
                                + "-fx-border-width: 2; -fx-border-radius: 10;");

                        // Top-left customer info
                        Label nameLabel = new Label("Name: " + CustomerNames[i]);
                        Label addressLabel = new Label("Address: Karachi, Pakistan");
                        Label meterLabel = new Label("Meter No: " + inputMeter);

                        VBox customerInfo = new VBox(5, nameLabel, addressLabel, meterLabel);
                        customerInfo.setAlignment(Pos.TOP_LEFT);
                        customerInfo.setPadding(new Insets(10, 0, 10, 0));

                        // Units box on the right
                        Label unitsLabel = new Label("Units Consumed: " + (int) units);
                        unitsLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: #0B3D91; -fx-font-size: 15px;");

                        Label priceLabel = new Label("Price per Unit: 22.4 PKR");
                        priceLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: #2E7D32; -fx-font-size: 15px;");

                        VBox unitsBox = new VBox(8, unitsLabel, priceLabel);
                        unitsBox.setPadding(new Insets(12));
                        unitsBox.setStyle("-fx-background-color: #f9f9f9; -fx-border-color: #0B3D91; "
                                + "-fx-border-width: 2; -fx-border-radius: 10; -fx-effect: dropShadow(gaussian, #888888, 6, 0.5, 0, 2);");
                        unitsBox.setAlignment(Pos.TOP_LEFT);

                        // Combine customer info + units box
                        HBox topSection = new HBox(50, customerInfo, unitsBox);
                        topSection.setAlignment(Pos.TOP_LEFT);

                        // Due date box
                        Label dueDateLabel = new Label("Due Date: 31/12/2025");
                        Label lateFeeLabel = new Label(String.format("Charges After Due Date: %.2f PKR", netPayable + 150));
                        HBox dueBox = new HBox(50, dueDateLabel, lateFeeLabel);
                        dueBox.setPadding(new Insets(10));
                        dueBox.setStyle("-fx-border-color: #151b54; -fx-border-width: 2; -fx-border-radius: 8;");
                        dueBox.setAlignment(Pos.CENTER_LEFT);

                        // Charges box
                        Label slabLabel = new Label(String.format("Slab Charges: %.2f PKR", baseBill));
                        slabLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: #0B3D91; -fx-font-size: 13px");

                        Label taxesLabel = new Label(String.format("Taxes & Surcharge: %.2f PKR", taxes));
                        taxesLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: #0B3D91; -fx-font-size: 14px");

                        Label totalLabel = new Label(String.format("Net Payable: %.2f PKR", netPayable));
                        totalLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: #2E7D32; -fx-font-size: 16px;"); // green and larger

                        VBox chargesBox = new VBox(8, slabLabel, taxesLabel, totalLabel);
                        chargesBox.setPadding(new Insets(10));
                        chargesBox.setStyle("-fx-border-color: #151b54; -fx-border-width: 2; -fx-border-radius: 8;");
                        chargesBox.setAlignment(Pos.TOP_LEFT);

                        // Style all labels consistently
                        for (Label lbl : new Label[]{nameLabel, addressLabel, meterLabel, unitsLabel, priceLabel, slabLabel, taxesLabel, dueDateLabel, lateFeeLabel, totalLabel}) {
                            lbl.setFont(Font.font("SansSerif", 14));
                            lbl.setTextFill(Color.web("#333333"));
                        }
                        // Back button
                        Button btnBack = new Button("Back");
                        btnBack.setStyle(btnStyle);
                        btnBack.setOnMouseEntered(ev -> btnBack.setStyle(btnHover));
                        btnBack.setOnMouseExited(ev -> btnBack.setStyle(btnStyle));
                        btnBack.setOnAction(ev -> layout.getChildren().setAll(titleBar, form, buttons, footer));

                        // Final bill layout
                        VBox billLayout = new VBox(20, billHeader, topSection, dueBox, chargesBox, btnBack);
                        billLayout.setAlignment(Pos.TOP_LEFT);
                        billLayout.setPadding(new Insets(25));
                        billLayout.setStyle("-fx-background-color: #ffffff; -fx-border-color: #151b54; "
                                + "-fx-border-width: 3; -fx-border-radius: 12;");

                        // Replace layout content with bill view
                        layout.getChildren().setAll(billLayout);
                        break;
                    }
                }

                if (!found) {
                    showAlert("Not Found", "No matching customer found.");
                }

            } catch (NumberFormatException ex) {
                showAlert("Invalid Input", "Meter number must be numeric.");
            }
        });
    }

    // ✅ Helper methods from your console program

    double calculateBill(int units) {
        double bill;
        if (units <= 100) {
            bill = units * 22.4;
        } else if (units <= 200) {
            bill = (100 * 22.4) + ((units - 100) * 28.91);
        } else if (units <= 300) {
            bill = (100 * 22.4) + (100 * 28.91) + ((units - 200) * 33.10);
        } else if (units <= 400) {
            bill = (100 * 22.4) + (100 * 28.91) + (100 * 33.10) + ((units - 300) * 37.99);
        } else if (units <= 500) {
            bill = (100 * 22.4) + (100 * 28.91) + (100 * 33.10) + (100 * 37.99) + ((units - 400) * 40.20);
        } else if (units <= 600) {
            bill = (100 * 22.4) + (100 * 28.91) + (100 * 33.10) + (100 * 37.99) + (100 * 40.20) + ((units - 500) * 41.62);
        } else if (units <= 700) {
            bill = (100 * 22.4) + (100 * 28.91) + (100 * 33.10) + (100 * 37.99)
                    + (100 * 40.20) + (100 * 41.62) + ((units - 600) * 42.76);
        } else {
            bill = (100 * 22.4) + (100 * 28.91) + (100 * 33.10) + (100 * 37.99)
                    + (100 * 40.20) + (100 * 41.62) + (100 * 42.76)
                    + ((units - 700) * 47.69);
        }
        return bill;
    }

    // Method to calculate taxes and surcharges
    double calculateTaxes(double baseBill, int units) {
        double fcSurcharge = units * 0.43; // Fuel surcharge
        double electricityDuty = baseBill * 0.015; // Duty
        double tvFee = 35; // Flat TV fee
        double gst = (baseBill + fcSurcharge + electricityDuty) * 0.17; // GST

        double incomeTax = 0;
        if (baseBill > 25000) {
            incomeTax = baseBill * 0.07;
        }

        return fcSurcharge + electricityDuty + gst + incomeTax + tvFee;
    }

    // Alert helper
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch();
    }
}
