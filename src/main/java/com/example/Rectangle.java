package com.example;

public class Rectangle {

    private final double width;
    private final double length;

    public Rectangle(double width, double length) {
        if (width <= 0 || length <= 0) {
            throw new IllegalArgumentException("ความกว้างและความยาวต้องมากกว่า 0");
        }
        this.width = width;
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public double getLength() {
        return length;
    }

    /** พื้นที่ = กว้าง x ยาว */
    public double area() {
        return width * length;
    }

    /** เส้นรอบรูป = 2 x (กว้าง + ยาว) */
    public double perimeter() {
        return 2 * (width + length);
    }

    /** เป็นสี่เหลี่ยมจัตุรัสหรือไม่ */
    public boolean isSquare() {
        return Double.compare(width, length) == 0;
    }
}