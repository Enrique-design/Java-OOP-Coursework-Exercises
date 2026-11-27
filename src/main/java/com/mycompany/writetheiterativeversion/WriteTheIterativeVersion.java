/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.writetheiterativeversion;

/**
 *
 * @author enriq
 */
public class WriteTheIterativeVersion {

    public static int sumDeliveries(int n) {
        if (n == 1) {
            return 1;
        }

        return n + sumDeliveries(n - 1);
    }

    public static int sumDeliveriesIterative(int n) {
        int total = 0;

        for (int i = 1; i <= n; i++) {
            total = total + i;
        }

        return total;
    }

    public static void main(String[] args) {
        System.out.println("Recursive: " + sumDeliveries(4));
        System.out.println("Iterative: " + sumDeliveriesIterative(4));
    }
}
