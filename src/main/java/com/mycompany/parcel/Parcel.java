/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.parcel;

/**
 *
 * @author enriq
 */
public class Parcel {
    private String trackingCode;
    private double weightKg;
    private boolean delivered;

    public Parcel() {
        trackingCode = "EPX0000000";
        weightKg = 1.0;
        delivered = false;
    }

    public Parcel(String trackingCode, double weightKg) {
        this();
        setTrackingCode(trackingCode);
        setWeightKg(weightKg);
    }

    public String getTrackingCode() {
        return trackingCode;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public boolean isDelivered() {
        return delivered;
    }

    public void setTrackingCode(String trackingCode) {
        this.trackingCode = trackingCode.trim().toUpperCase();
    }

    public void setWeightKg(double weightKg) {
        if (weightKg > 0 && weightKg <= 30) {
            this.weightKg = weightKg;
        } else {
            System.out.println("Invalid parcel weight.");
        }
    }

    public void markDelivered() {
        delivered = true;
    }

    public void display() {
        System.out.println("Tracking Code: " + trackingCode);
        System.out.println("Weight: " + weightKg + " kg");
        System.out.println("Delivered: " + delivered);
        System.out.println();
    }
}