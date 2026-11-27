import com.mycompany.parcel.Parcel;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author enriq
 */
public class DispatchDriver {
    public static void main(String[] args) {
        Parcel[] parcels = new Parcel[3];

        parcels[0] = new Parcel();
        parcels[1] = new Parcel(" epx0045128 ", 12.5);
        parcels[2] = new Parcel("EPX1234567", 8.0);

        parcels[1].setWeightKg(35);
        parcels[1].markDelivered();

        double totalWeight = 0;

        for (int i = 0; i < parcels.length; i++) {
            parcels[i].display();
            totalWeight = totalWeight + parcels[i].getWeightKg();
        }

        System.out.println("Total weight: " + totalWeight + " kg");
    }
} 

