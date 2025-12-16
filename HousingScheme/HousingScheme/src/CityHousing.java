public class CityHousing {
    private final String cityName;
    private HousingSociety[] societies;
    private int societyCount;
    private static final int DEFAULT_CAPACITY = 50;

    public CityHousing(String cityName) {
        this.cityName = cityName;
        this.societies = new HousingSociety[DEFAULT_CAPACITY];
        this.societyCount = 0;
    }

    public HousingSociety[] getSocieties() { return this.societies; }
    public int getSocietyCount() { return this.societyCount; }

    public void addSociety(HousingSociety society) {
        if (this.societyCount == this.societies.length) {
            int newCapacity = this.societies.length * 2;
            HousingSociety[] newSocieties = new HousingSociety[newCapacity];

            for (int i = 0; i < this.societyCount; i++) {
                newSocieties[i] = this.societies[i];
            }
            this.societies = newSocieties;
        }
        this.societies[this.societyCount] = society;
        this.societyCount++;
    }

    public HousingSociety findSociety(String name) {
        for (int i = 0; i < this.societyCount; i++) {
            if (this.societies[i].getName().equals(name)) {
                return this.societies[i];
            }
        }
        return null;
    }

    public boolean bookPlot(String societyName, String blockName, String plotId) {
        HousingSociety society = findSociety(societyName);
        if (society != null) {
            return society.bookPlot(blockName, plotId);
        }
        return false;
    }

    public boolean cancelPlot(String societyName, String blockName, String plotId) {
        HousingSociety society = findSociety(societyName);
        if (society != null) {
            return society.cancelPlot(blockName, plotId);
        }
        return false;
    }

    public Plot findFirstAvailableRes1KanalCornerPlot() {
        for (int i = 0; i < this.societyCount; i++) {
            HousingSociety society = this.societies[i];
            Block[] blocks = society.getBlocks();
            for (int j = 0; j < society.getBlockCount(); j++) {
                Block block = blocks[j];
                Plot[][] plots = block.getPlots();

                for (int street = 0; street < plots.length; street++) {
                    for (int plot = 0; plot < plots[street].length; plot++) {
                        Plot currentPlot = plots[street][plot];

                        if (street == 2 && currentPlot.isAvailable() && currentPlot.isCorner()) {
                            if (currentPlot.getType() == PlotType.RES_1_KANAL) {
                                return currentPlot;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }
}