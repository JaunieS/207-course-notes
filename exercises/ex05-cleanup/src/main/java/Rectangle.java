/** A rectangle with a width and a height. */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Creates a rectangle with the given dimensions.
   *
   * @param width the width of the rectangle
   * @param height the height of the rectangle
   */
  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  /**
   * Computes the area of this rectangle.
   *
   * @return the product of the width and height
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales both dimensions of this rectangle by the given factor.
   *
   * @param factor the multiplier for the width and height
   */
  public void scale(double factor) {
    width *= factor;
    height *= factor;
  }

  /**
   * Compares the areas of this rectangle and another rectangle.
   *
   * @param other the rectangle to compare with
   * @return whether this rectangle has a strictly larger area
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
