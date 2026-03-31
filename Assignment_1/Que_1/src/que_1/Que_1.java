/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package que_1;

/**
 *
 * @author root
 */
public class Que_1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         // ===============================
        // Upcasting (Superclass reference)
        // ===============================
        Shape s1 = new Rectangle("Blue", 10, 5);
        Shape s2 = new Triangle("Green", 8, 6);

        // ===============================
        // Polymorphism
        // ===============================
        System.out.println(s1);   // Calls Rectangle's toString()
        System.out.println(s2);   // Calls Triangle's toString()

        // ===============================
        // Downcasting
        // ===============================
        if (s1 instanceof Rectangle) {
            Rectangle r = (Rectangle) s1; // Downcasting
            System.out.println("Rectangle Area (Downcast): " + r.getArea());
        }

        if (s2 instanceof Triangle) {
            Triangle t = (Triangle) s2; // Downcasting
            System.out.println("Triangle Area (Downcast): " + t.getArea());
        }
    }
}
