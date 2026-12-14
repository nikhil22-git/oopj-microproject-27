/**
 * Rectangle.java
 * Statement 27 - Rectangle Operations
 *
 * A Rectangle has a length and a breadth. Its methods take ANOTHER Rectangle
 * as a parameter and compare it with the current one (this).
 *
 * Concepts shown in this file:
 *   1. Objects as parameters  -> hasEqualArea(Rectangle other), isIdentical(Rectangle other), larger(Rectangle other)
 *   2. Returning objects      -> larger() returns a Rectangle
 *   3. Boolean methods        -> hasEqualArea() and isIdentical() return true/false
 */
public class Rectangle {

    // Private fields (encapsulation)
    private double length;
    private double breadth;

    // Constructor: creates a rectangle after checking the sizes are valid
    public Rectangle(double length, double breadth) {
        if (length <= 0 || breadth <= 0) {
            throw new IllegalArgumentException(
                "Length and breadth must be greater than 0 (got " + length + " x " + breadth + ")");
        }
        this.length = length;
        this.breadth = breadth;
    }

    // Getters
    public double getLength() {
        return length;
    }

    public double getBreadth() {
        return breadth;
    }

    // Area of this rectangle
    public double area() {
        return length * breadth;
    }

    /**
     * BOOLEAN METHOD + OBJECT AS PARAMETER
     * Returns true if this rectangle and 'other' have the same area.
     * Example: 4x6 and 3x8 both have area 24, so this returns true.
     */
    public boolean hasEqualArea(Rectangle other) {
        if (other == null) {
            return false;                    // nothing to compare with
        }
        return this.area() == other.area();
    }

    /**
     * BOOLEAN METHOD + OBJECT AS PARAMETER
     * Returns true if both rectangles have the same length AND same breadth
     * (identical in size). Note: 4x6 and 6x4 have equal area but are
     * NOT identical in size here, because length and breadth differ.
     */
    public boolean isIdentical(Rectangle other) {
        if (other == null) {
            return false;
        }
        return this.length == other.length && this.breadth == other.breadth;
    }

    /**
     * RETURNING AN OBJECT + OBJECT AS PARAMETER
     * Returns whichever rectangle has the larger area.
     * If both areas are equal, the current rectangle (this) is returned.
     * If 'other' is null, the current rectangle is returned.
     */
    public Rectangle larger(Rectangle other) {
        if (other == null) {
            return this;
        }
        if (other.area() > this.area()) {
            return other;
        }
        return this;
    }

    // Readable text form, e.g. "Rectangle[4.0 x 6.0, area = 24.0]"
    @Override
    public String toString() {
        return "Rectangle[" + length + " x " + breadth + ", area = " + area() + "]";
    }
}
