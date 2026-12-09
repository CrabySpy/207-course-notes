
/**
 * Represents a rectangle with a width and height.
 */
public class Rectangle {
    private double width;
    private double height;

    /**
     * Constructs a rectangle with the specified dimensions.
     *
     * @param w the initial width
     * @param h the initial height
     */
    public Rectangle(double w, double h) {
        this.width = w;
        this.height = h;
    }

    /**
     * Calculates the area of this rectangle.
     *
     * @return the area of the rectangle
     */
    public double area() {
        return width * height;
    }

    /**
     * Scales the rectangle by the specified factor.
     *
     * @param factor the factor by which to scale both dimensions
     */
    public void scale(double factor) {
        width = width * factor;
        height = height * factor;
    }

    /**
     * Checks whether this rectangle has a greater area than another.
     *
     * @param other the rectangle to compare against
     * @return true if this rectangle has a greater area; false otherwise
     */
    public boolean isLargerThan(Rectangle other) {
        if (area() > other.area()) {
            return true;
        } else {
            return false;
        }
    }
}
