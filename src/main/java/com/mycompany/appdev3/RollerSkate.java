/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.appdev3;

/**
 *
 * @author Jeffrey
 */
public class RollerSkate extends Product {
    public int totalWheel;
    
    public RollerSkate(String newName, int newPrice, int newTotalWheel) {
        this.name = newName;
        this.price = newPrice;
        this.totalWheel = newTotalWheel;
    }
}
