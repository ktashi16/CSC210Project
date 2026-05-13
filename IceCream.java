//Team members: Karma Gurung and Karyn Houston
//Course: CSC 210 0900 [31522]
//Date: May 5, 2026

/*
Description:
This project is a JavaFx application that allows the user to log in, enter quantities
of items, and calculate subtotal, tax, and total cost using a separate GroceryStore class.
 */

package com.example.project_csc;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;

public class IceCream extends Application {

    // Textfields for Login
    private TextField txtUsername;
    private TextField txtPassword;

    // Label to show messages eg. Login successful/unsuccessful
    private Label resultLabel;

    // Textfields for grocery quantities
    private TextField Qty;
    private TextField Qty1;
    private TextField Qty2;
    private TextField Qty3;

    public static void main(String[] args) {
        launch(args); // starts JavaFx app

    }

    @Override
    public void start(Stage primaryStage) {

        // Labels for login screen
        Label lblUsername = new Label("Username"); //Make a label control
        Label lblPassword = new Label("Password");//Make another label

        // input fields for username and password
        txtUsername = new TextField();
        txtPassword = new TextField();

        // login button
        Button btnOk = new Button("Login");

        // when clicked it runs ResulButtonHandler
        btnOk.setOnAction(new ResultButtonHandler(primaryStage));

        // Cancel button
        Button btnCancel = new Button("Cancel");

        // Create an empty Label to show login result.
        resultLabel = new Label();

        // VBox vbox = new VBox(10, btnOk, btnCancel, resultLabel);
        // Grid layout for login screen
        GridPane gp = new GridPane();
        gp.setVgap(20);
        gp.setHgap(20);

        // add username and password labels
        gp.add(lblUsername, 0, 0);
        gp.add(lblPassword, 0, 1);

        // add input fields
        gp.add(txtUsername, 1, 0);
        gp.add(txtPassword, 1, 1);

        // add buttons
        gp.add(btnOk, 1, 2);
        gp.add(btnCancel, 2, 2);

        // add result label
        gp.add(resultLabel, 1, 3);


        // Show login screen
        Scene scene = new Scene(gp, 600, 400);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // This method converts text to number (quantity)
    public double getQuantity(TextField tf) {

            // if empty, treat as 0
            if (tf.getText().isEmpty()) {
                return 0;
            }
            // try to convert text to double
            return Double.parseDouble(tf.getText());

    }

    /*
     * Handles login button click
     */

    class ResultButtonHandler implements EventHandler<ActionEvent> {

        public Stage stage;

        public ResultButtonHandler(Stage stage) {

            this.stage = stage;
        }

       @Override
        public void handle(ActionEvent event) {

            // Get the String for username
            String txtUser = txtUsername.getText();

            // Get the String for password
            String txtPass = txtPassword.getText();

            // Check if correct
            if (txtUser.equals("karma") && txtPass.equals("karyn")) {
                resultLabel.setText("Login Successful");

                // Go to grocery store / change of screen
                showGroceryScreen(stage);
            }
            else {
                resultLabel.setText("Login Unsuccessful");

            }

        }
    }

    // This creates the GroceryStore calculator screen
    public void showGroceryScreen(Stage primaryStage) {

        //Quantity input fields
        Qty = new TextField();
        Qty1 = new TextField();
        Qty2 = new TextField();
        Qty3 = new TextField();

        // object that holds items and prices
        GroceryStore gc = new GroceryStore();

        // Labels for UI
        Label lblMenu = new Label("Grocery Store Lists");
        Label itemHeader = new Label("Items");
        Label priceHeader = new Label("Prices");
        Label qtyHeader = new Label("Quantity");
        Label subTotal = new Label("Subtotal: ");
        Label tax = new Label("Tax: ");
        Label total = new Label("Total: ");

        // Get Items
        String[] items = gc.getProducts();

        // Show items
        Label item1 = new Label(items[0]);
        Label item2 = new Label(items[1]);
        Label item3 = new Label(items[2]);
        Label item4 = new Label(items[3]);

        // Get unit prices
        double[] price = gc.getUnitCosts();

        // Show prices formatted as $
        Label price1 = new Label(String.format("$%.2f", price[0]));
        Label price2 = new Label(String.format("$%.2f", price[1]));
        Label price3 = new Label(String.format("$%.2f", price[2]));
        Label price4 = new Label(String.format("$%.2f", price[3]));

        // Calculate button
        Button calculateItems = new Button("Calculate");
        calculateItems.setOnAction(new CalculateButtonHandler(subTotal, tax, total));

        // Clear Button
        Button clearItems = new Button("Clear");

        // Put all quantity fields in an array so we can loop
        TextField[] fields = {Qty, Qty1, Qty2, Qty3};
        clearItems.setOnAction(new ClearButtonHandler(fields, subTotal, tax, total));

        // Layout
        GridPane gp = new GridPane();

        // Headers
        gp.add(lblMenu, 1, 0);
        gp.add(itemHeader, 0, 1);
        gp.add(priceHeader, 1, 1);
        gp.add(qtyHeader, 2, 1);

        // Items
        gp.add(item1, 0, 2);
        gp.add(item2, 0, 3);
        gp.add(item3, 0, 4);
        gp.add(item4, 0, 5);

        // Prices
        gp.add(price1, 1, 2);
        gp.add(price2, 1, 3);
        gp.add(price3, 1, 4);
        gp.add(price4, 1, 5);

        gp.setVgap(20);
        gp.setHgap(20);

        // Quantity input boxes
        gp.add(Qty, 2, 2);
        gp.add(Qty1, 2, 3);
        gp.add(Qty2, 2, 4);
        gp.add(Qty3, 2, 5);

        // Buttons
        gp.add(calculateItems, 1, 6);
        gp.add(clearItems, 2, 6);

        // Totals
        gp.add(subTotal, 0, 7);
        gp.add(tax, 0, 8);
        gp.add(total, 0, 9);

        // Show grocery scene
        Scene scene = new Scene(gp, 600, 400);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /*
     * Clears all inputs and resets totals
     */

    class ClearButtonHandler implements EventHandler<ActionEvent> {

        TextField[] fields = {};
        Label subTotalLabel;
        Label taxLabel;
        Label totalLabel;

        public ClearButtonHandler(TextField[] fields, Label subTotalLabel, Label taxLabel, Label totalLabel) {

            this.fields = fields;
            this.subTotalLabel = subTotalLabel;
            this.taxLabel = taxLabel;
            this.totalLabel = totalLabel;

        }

        @Override
        public void handle(ActionEvent event) {

            // Clear all quantity fields
            for (TextField tf : fields) {
                tf.clear();

            }
            // Reset Labels
            subTotalLabel.setText("Subtotal: ");
            taxLabel.setText("Tax: ");
            totalLabel.setText("Total: ");
        }
    }

    /*
     * Calculates subtotal, tax, total
     */

    class CalculateButtonHandler implements EventHandler<ActionEvent> {

        private Label subTotalLabel;
        private Label taxLabel;
        private Label totalLabel;

        public CalculateButtonHandler(Label subTotalLabel, Label taxLabel, Label totalLabel) {

            this.subTotalLabel = subTotalLabel;
            this.taxLabel = taxLabel;
            this.totalLabel = totalLabel;
        }

            @Override
            public void handle (ActionEvent event){

                try {
                    // Get quantites from textfields
                    double q0 = getQuantity(Qty);
                    double q1 = getQuantity(Qty1);
                    double q2 = getQuantity(Qty2);
                    double q3 = getQuantity(Qty3);

                    // Create GroceryStore object to access its methods
                    GroceryStore gc = new GroceryStore();

                    // Store all quantities in an array
                    double[] quantities = {q0, q1, q2, q3};

                    // Calculate subtotal using GroceryStore method
                    double subtotal = gc.calculateCost(quantities);

                    // Calculate tax based on subtotal
                    double tax = gc.calculateTax(subtotal);

                    // Calculate total cost including tax
                    double total = gc.calculateTotalCost(subtotal);

                    // Show results
                    subTotalLabel.setText("Subtotal: $" + String.format("%.2f", subtotal));
                    taxLabel.setText("Tax: $" + String.format("%.2f", tax));
                    totalLabel.setText("Total: $" + String.format("%.2f", total));
                }
                catch (NumberFormatException e){
                    // handle invalid input (example letters)
                    subTotalLabel.setText("Error! Enter valid numbers");
                }

            }
        }
    }






