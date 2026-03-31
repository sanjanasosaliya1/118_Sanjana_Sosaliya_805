/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package que_1;

/**
 *
 * @author root
 */
class Rectangle extends Shape {
    private int length;
    private int width;

    // Constructor
    public Rectangle(String color, int length, int width) {
        super(color); // calling superclass constructor
        this.length = length;
        this.width = width;
    }

    // Implement getArea()
    @Override
    public double getArea() {
        return length * width;
    }

    @Override
    public String toString() {
        return "Rectangle [" + super.toString() +
                ", Length=" + length +
                ", Width=" + width +
                ", Area=" + getArea() + "]";
    }
}
