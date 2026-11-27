/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.countoverlimit;

/**
 *
 * @author enriq
 */
public class CountOverLimit {

    public static int countOverLimit(double[] weights) {
        int count = 0;

        for (double weight : weights) {
            if (weight > 30) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        double[] weights = {12.5, 31.0, 4.25, 30.0};

        System.out.println("Parcels over limit: "
                + countOverLimit(weights));
    }
}
