public class Park {
    private final String name;
    private final ShapeType shape;
    private final double[] dimensions;
    private final double areaSqUnits;

    public Park(String name, ShapeType shape, double[] dimensions) {
        this.name = name;
        this.shape = shape;
        this.dimensions = dimensions;
        this.areaSqUnits = calculateArea();
    }

    public double getAreaSqUnits() { return this.areaSqUnits; }

    private double calculateArea() {
        if (this.shape == ShapeType.RECTANGLE) {
            return this.dimensions[0] * this.dimensions[1];
        } else if (this.shape == ShapeType.TRAPEZOID) {
            return ((this.dimensions[0] + this.dimensions[1]) / 2.0) * this.dimensions[2];
        } else if (this.shape == ShapeType.L_SHAPE) {
            return (this.dimensions[0] * this.dimensions[1]) + (this.dimensions[2] * this.dimensions[3]);
        }
        return 0.0;
    }

    public String toString() {
        return String.format("Park '%s' (%s, Area %.0f su)",
                this.name,
                this.shape.name(),
                this.areaSqUnits);
    }
}