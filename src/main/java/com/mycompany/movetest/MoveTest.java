/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.movetest;

/**
 *
 * @author enriq
 */
import java.awt.Point;
public class MoveTest {
public static void moveDrop(Point p) {
        p.translate(1, 1);
    }

    public static void main(String[] args) {
        Point drop = new Point(5, 1);
        moveDrop(drop);

        System.out.println(drop.x + ", " + drop.y);

        Point spare = null;

        if (spare != null) {
            System.out.println(spare.x);
        } else {
            System.out.println("Spare point is null");
        }
    }
}
    
  
