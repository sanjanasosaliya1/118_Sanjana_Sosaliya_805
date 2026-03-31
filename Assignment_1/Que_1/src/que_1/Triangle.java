/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package que_1;

/**
 *
 * @author root
 */
public class Triangle extends Shape {
    private int base;
    private int height;

    // Constructor
    public Triangle(String color, int base, int height) {
        super(color); // calling superclass constructor
        this.base = base;
        this.height = height;
    }

    // Implement getArea()
    @Override
    public double getArea() {
        return 0.5 * base * height;
    }

    @Override
    public String toString() {
        return "Triangle [" + super.toString() +
                ", Base=" + base +
                ", Height=" + height +
                ", Area=" + getArea() + "]";
    }
}