public class Block {
    private final String blockName;
    private final int[] streetLengths = {10, 11, 12, 13, 14};
    private Plot[][] plots;

    private Park[] parks;
    private int parkCount;
    private CommercialMarket market;

    private static final int PARKING_MODULO = 5;
    private static final int CORNER_MODULO = 4;

    public Block(String name) {
        this.blockName = name;
        this.plots = new Plot[streetLengths.length][];

        for (int i = 0; i < streetLengths.length; i++) {
            int streetIndex = i + 1;
            int streetLength = streetLengths[i];
            this.plots[i] = new Plot[streetLength];

            PlotType baseType;
            ShapeType shape;
            double[] dimensions;

            if (streetIndex == 1) {
                baseType = PlotType.RES_5_MARLA;
                shape = ShapeType.RECTANGLE;
                dimensions = new double[]{25.0, 45.0};
            } else if (streetIndex == 2) {
                baseType = PlotType.RES_10_MARLA;
                shape = ShapeType.RECTANGLE;
                dimensions = new double[]{50.0, 90.0};
            } else if (streetIndex == 3) {
                baseType = PlotType.RES_1_KANAL;
                shape = ShapeType.TRAPEZOID;
                dimensions = new double[]{80.0, 90.0, 100.0};
            } else if (streetIndex == 4) {
                baseType = PlotType.COMM_SHOP;
                shape = ShapeType.RECTANGLE;
                dimensions = new double[]{20.0, 30.0};
            } else {
                baseType = PlotType.COMM_OFFICE;
                shape = ShapeType.RECTANGLE;
                dimensions = new double[]{40.0, 60.0};
            }

            for (int j = 0; j < streetLength; j++) {
                int plotIndex = j + 1;
                String plotId = streetIndex + "-" + (plotIndex < 10 ? "00" : (plotIndex < 100 ? "0" : "")) + plotIndex;

                PlotType currentType = baseType;
                Plot plot;

                if (plotIndex % PARKING_MODULO == 0) {
                    currentType = PlotType.PARKING;
                    plot = new Plot(plotId, currentType, ShapeType.RECTANGLE, new double[]{10.0, 15.0});
                }
                else if ((streetIndex >= 1 && streetIndex <= 3) && (plotIndex % CORNER_MODULO == 0)) {

                    double[] cornerDims = {dimensions[0], dimensions[1], dimensions[0] / 2.0};
                    plot = new CornerPlot(plotId, currentType, ShapeType.RECTANGLE, cornerDims);
                }
                else {
                    plot = new Plot(plotId, currentType, shape, dimensions);
                }

                this.plots[i][j] = plot;
            }
        }

        preloadAmenities();
    }

    private void preloadAmenities() {
        this.parks = new Park[2];
        this.parkCount = 0;

        Park park1 = new Park("Central Park", ShapeType.RECTANGLE, new double[]{200.0, 300.0});
        this.parks[0] = park1;
        this.parkCount++;

        Park park2 = new Park("Community Garden", ShapeType.L_SHAPE, new double[]{50.0, 50.0, 30.0, 30.0});
        this.parks[1] = park2;
        this.parkCount++;

        this.market = new CommercialMarket(this.blockName + " Market", 16);
    }

    public String getBlockName() { return this.blockName; }
    public Plot[][] getPlots() { return this.plots; }
    public Park[] getParks() { return this.parks; }
    public int getParkCount() { return this.parkCount; }
    public CommercialMarket getMarket() { return this.market; }

    public Plot findPlot(String plotId) {
        for (int i = 0; i < this.plots.length; i++) {
            for (int j = 0; j < this.plots[i].length; j++) {
                if (this.plots[i][j].getPlotId().equals(plotId)) {
                    return this.plots[i][j];
                }
            }
        }
        return null;
    }

    public boolean bookPlot(String plotId) {
        Plot plot = findPlot(plotId);
        if (plot != null) {
            return plot.book();
        }
        return false;
    }

    public boolean cancelPlot(String plotId) {
        Plot plot = findPlot(plotId);
        if (plot != null) {
            return plot.cancel();
        }
        return false;
    }

    public int getAvailablePlotCount() {
        int availableCount = 0;
        for (int i = 0; i < this.plots.length; i++) {
            for (int j = 0; j < this.plots[i].length; j++) {
                if (this.plots[i][j].isAvailable()) {
                    availableCount++;
                }
            }
        }
        return availableCount;
    }

    public int getTotalPlotCount() {
        int totalCount = 0;
        for (int i = 0; i < this.plots.length; i++) {
            totalCount += this.plots[i].length;
        }
        return totalCount;
    }

    public String getLayoutSummary() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Layout for Block %s (%d total plots, %d available):\n",
                this.blockName, getTotalPlotCount(), getAvailablePlotCount()));

        for (int i = 0; i < this.plots.length; i++) {
            sb.append("  Street " + (i + 1) + ": ");
            for (int j = 0; j < this.plots[i].length; j++) {
                sb.append(this.plots[i][j].isAvailable() ? 'A' : 'X');
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}