//Team members: Karma Gurung and Karyn Houston
//Course: CSC 210 0900 [31522]
//Date: May 5, 2026

/*
Description:
This class stores grocery items, prices, and tax rate,
and provides methods to calculate costs.
 */

package com.example.project_csc;

public class GroceryStore {

    private String[][] storeCredentials = {
            {"karma", "karyn"},
            {"Wholefoods", "120 Chambers"}};

    // Array of product names
    private String[] products = {"Apple", "Bread", "Milk", "Chicken"};

    // Corresponding unit prices for each product
    private double[] unitCosts = {0.40, 3.99, 6.30, 8.99};

    // Tax rate (8%)
    private double taxRate = 0.08;

    //Returns username
    public String getUsername(){
        return storeCredentials[0][0];
    }

    //Returns password
    public String getPassword(){
        return storeCredentials[0][1];
    }


    // Returns list of product names
    public String[] getProducts() {
        return products;
    }

    /*
     * Returns the price of a specific product
     * If product not found, returns -1
     */

    public double getPrice(String product) {
        for (int i = 0; i < products.length; i++) {
            if (products[i].equals(product)) {
                return unitCosts[i];
            }
        }
        return -1;
    }
    /*
     * Returns all unit costs
     */

    public double[] getUnitCosts () {

        return unitCosts;
    }

    /*
     * Calculates subtotal based on quantities
     * Parameter: array of quantities entered by user
     */
    public double calculateCost(double[] quantities) {
        double total = 0;

        for (int i = 0; i < quantities.length; i++) {
            total += quantities[i] * unitCosts[i];
        }

        return total;
    }

    //Calculates tax based on subtotal
    public double calculateTax(double cost) {
        return cost * taxRate;
    }

    //Calculates total cost including tax
    public double calculateTotalCost(double cost) {
        return cost + calculateTax(cost);

    }
}

