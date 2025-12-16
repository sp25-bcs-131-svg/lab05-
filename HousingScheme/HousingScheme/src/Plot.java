public class Plot {
    protected final String plotId;
    protected final PlotType type;
    protected final ShapeType shape;
    protected final double[] dimensions;
    protected final double areaSqUnits;
    protected boolean isAvailable;

    protected static final double CORNER_PREMIUM = 1.08;

    public Plot(String plotId, PlotType type, ShapeType shape, double[] dimensions) {
        this.plotId = plotId;
        this.type = type;
        this.shape = shape;
        this.dimensions = dimensions;
        this.areaSqUnits = calculateArea();
        this.isAvailable = true;
    }

    public String getPlotId() { return this.plotId; }
    public PlotType getType() { return this.type; }
    public double getAreaSqUnits() { return this.areaSqUnits; }
    public boolean isAvailable() { return this.isAvailable; }
    public boolean isCorner() { return false; }

    public double calculateArea() {
        if (this.shape == ShapeType.RECTANGLE) {
            return this.dimensions[0] * this.dimensions[1];
        } else if (this.shape == ShapeType.TRAPEZOID) {
            return ((this.dimensions[0] + this.dimensions[1]) / 2.0) * this.dimensions[2];
        } else if (this.shape == ShapeType.L_SHAPE) {
            return (this.dimensions[0] * this.dimensions[1]) + (this.dimensions[2] * this.dimensions[3]);
        }
        return 0.0;
    }

    public long getPrice() {
        return this.type.getBasePrice();
    }

    public boolean book() {
        if (this.isAvailable) {
            this.isAvailable = false;
            return true;
        }
        return false;
    }

    public boolean cancel() {
        if (!this.isAvailable) {
            this.isAvailable = true;
            return true;
        }
        return false;
    }

    public String toString() {
        String status = this.isAvailable ? "Available" : "Booked";
        String corner = this.isCorner() ? " CORNER" : "";
        String priceStr = String.valueOf(getPrice());

        return String.format("%s (%s%s, Area %.0f su, Price %s PKR) - %s",
                this.plotId,
                this.type.name(),
                corner,
                this.areaSqUnits,
                priceStr,
                status);
    }
}