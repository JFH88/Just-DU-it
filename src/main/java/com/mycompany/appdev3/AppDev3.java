/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.appdev3;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Jeffrey
 */
public class AppDev3 {

    public static void main(String[] args) {
        int inputNumber = 0;
        Scanner scanner = new Scanner(System.in);
        
        ArrayList<Product> footwearList = new ArrayList();
        
        do {            
            do {                
                printMainMenu();
                inputNumber = scanner.nextInt();
            } while (inputNumber < 1 && inputNumber > 5);
            
            switch (inputNumber) {
                case 1:
                    Product newProduct = newOrUpdateProduct();
                    footwearList.add(newProduct);
                    System.out.println("Foot wear added successfully !!");
                    break;
                case 2:
                    if (footwearList.isEmpty()) {
                        System.out.println("There are no footwears to display !");
                    } else {
                        printAllProduct(footwearList);
                    }
                    break;
                case 3:
                    if (footwearList.isEmpty()) {
                        System.out.println("There are no footwears to display !");
                    } else {
                        printAllProduct(footwearList);
                        int indexToUpdate;

                        do {                     
                            System.out.println("Input footwear index to update : ");
                            indexToUpdate = scanner.nextInt();
                        } while (indexToUpdate < 0 || indexToUpdate > footwearList.size()-1);

                        Product updatedProduct = newOrUpdateProduct();

                        if (updatedProduct instanceof Heels) {
                            System.out.println("INSTANCE OF HEELS");
                        } else if (updatedProduct instanceof RollerSkate) {
                            System.out.println("INSTANCE OF ROLLERSKATE");
                        } else {
                            System.out.println("Just product");
                        }

                        footwearList.set(indexToUpdate, updatedProduct);

                        System.out.println("Footwear updated successfully !!");
                    }
                    break;
                case 4:
                    if (footwearList.isEmpty()) {
                        System.out.println("There are no footwears to display !");
                    } else {
                        printAllProduct(footwearList);
                        int indexToDelete;

                        do {                     
                            System.out.println("Input footwear index to update : ");
                            indexToDelete = scanner.nextInt();
                        } while (indexToDelete < 0 || indexToDelete > footwearList.size()-1);

                        footwearList.remove(indexToDelete);

                        System.out.println("Footwear deleted successfully !!");
                    }
                    break;
                case 5:
                    System.out.println("Thanks for using Just DU It Programn !");
            }
        } while (inputNumber != 5);
    }
    
    public static void printMainMenu() {
        System.out.println("Just DU It !!");
        System.out.println("=============");
        System.out.println("1. Add Footwear");
        System.out.println("2. VIew Footwear");
        System.out.println("3. Update Footwear");
        System.out.println("4. Delete Footwear");
        System.out.println("5. Exit");
        System.out.println(">> ");
    }
    
    public static Product newOrUpdateProduct() {
        String newName;
        int newPrice;
        String newType;
        
        Scanner scanner = new Scanner(System.in);

        do {                        
            System.out.println("Footwear name [3 - 25 characters]: ");
            newName = scanner.next();
        } while (newName.length() < 3 || newName.length() > 25);

        do {                        
            System.out.print("Footwear price [more than 10000]: ");
            newPrice = scanner.nextInt();
        } while (newPrice <= 10000);

        do {                        
            System.out.println("Footwear type [Heels / RollerSkate]: ");
            newType = scanner.next();
        } while (newType.compareTo("Heels") != 0  && newType.compareTo("RollerSkate") != 0);

        if (newType.compareTo("Heels") == 0) {
            float newHeight;

            do {                            
                System.out.println("Footwear height [1.0 - 9.0]: ");
                newHeight = scanner.nextFloat();
            } while (newHeight < 1.0 && newHeight > 9.0);

            Heels newHeels = new Heels(newName, newPrice, newPrice);

            return newHeels;
        } else if (newType.compareTo("RollerSkate") == 0) {
            int newTotalWheel;

            do {                            
                System.out.print("Footwear total wheel [2 - 4 inclusive]: ");
                newTotalWheel = scanner.nextInt();
            } while (newTotalWheel < 2 && newTotalWheel > 4);

            RollerSkate newRollerSkate = new RollerSkate(newName, newPrice, newTotalWheel);

            return newRollerSkate;
        } else {
            System.out.println("Error in the code!");
            return null;
        }
    }
    
    public static void printAllProduct(ArrayList<Product> footwearList) {
        
            for (int i = 0; i < 80; i++) {
                System.out.print("=");
            }
            System.out.println();

            System.out.printf("| %2s | %-30s | %-10s | %-10s | %-13s |\n", "No", "Name", "Price", "Height", "Total Wheel");

            for (int i = 0; i < 80; i++) {
                System.out.print("=");
            }
            System.out.println();

            for (int i = 0; i < footwearList.size(); i++) {
                if (footwearList.get(i) instanceof Heels) {
                    Heels currHeels = (Heels) footwearList.get(i);
                    System.out.printf("| %2d | %-30s | %-10d | %-10s | %-13s |\n", i, currHeels.name, currHeels.price, currHeels.height + " cm", "-");
                } else if (footwearList.get(i) instanceof RollerSkate) {
                    RollerSkate currRollerSkate = (RollerSkate) footwearList.get(i);
                    System.out.printf("| %2d | %-30s | %-10d | %-10s | %-13s |\n", i, currRollerSkate.name, currRollerSkate.price, "-", currRollerSkate.totalWheel);
                } else {
                    System.out.println("Error in the print menu");
                }
            }

            for (int i = 0; i < 80; i++) {
                System.out.print("=");
            }
            System.out.println("\n");
    }
}


// bisakah variabel di dalam static diberi public

// apakah angkanya ini inklusif/eksklusif