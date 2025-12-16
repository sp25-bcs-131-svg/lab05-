public class CornerPlot extends Plot {

    public CornerPlot(String plotId, PlotType type, ShapeType shape, double[] dimensions) {
        super(plotId, type, shape, dimensions);
    }

    @Override
    public long getPrice() {
        long basePrice = this.type.getBasePrice();
        return (long) (basePrice * CORNER_PREMIUM);
    }

    @Override
    public boolean isCorner() {
        return true;
    }

    @Override
    public double calculateArea() {
        if (this.shape == ShapeType.RECTANGLE) {

            if (this.shape == ShapeType.RECTANGLE && this.dimensions.length >= 3) {

                double depth = this.dimensions[1];
                double area1 = this.dimensions[0] * depth;
                double area2 = (this.dimensions.length > 2) ? this.dimensions[2] * depth : 0.0;
                return area1 + area2;
            }
            return super.calculateArea();
        }

        return super.calculateArea();
    }
}