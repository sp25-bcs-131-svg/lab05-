public class HousingSociety {
    private final String name;
    private Block[] blocks;
    private int blockCount;
    private static final int DEFAULT_CAPACITY = 3;

    public HousingSociety(String name) {
        this.name = name;
        this.blocks = new Block[DEFAULT_CAPACITY];
        this.blockCount = 0;

        addBlock(new Block("A"));
        addBlock(new Block("B"));
        addBlock(new Block("C"));
    }

    public String getName() { return this.name; }
    public Block[] getBlocks() { return this.blocks; }
    public int getBlockCount() { return this.blockCount; }

    public void addBlock(Block block) {
        if (this.blockCount == this.blocks.length) {
            int newCapacity = this.blocks.length * 2;
            Block[] newBlocks = new Block[newCapacity];

            for (int i = 0; i < this.blockCount; i++) {
                newBlocks[i] = this.blocks[i];
            }
            this.blocks = newBlocks;
        }
        this.blocks[this.blockCount] = block;
        this.blockCount++;
    }

    public Block findBlock(String name) {
        for (int i = 0; i < this.blockCount; i++) {
            if (this.blocks[i].getBlockName().equals(name)) {
                return this.blocks[i];
            }
        }
        return null;
    }

    public boolean bookPlot(String blockName, String plotId) {
        Block block = findBlock(blockName);
        if (block != null) {
            return block.bookPlot(plotId);
        }
        return false;
    }

    public boolean cancelPlot(String blockName, String plotId) {
        Block block = findBlock(blockName);
        if (block != null) {
            return block.cancelPlot(plotId);
        }
        return false;
    }

    public int getAvailablePlotCount() {
        int totalAvailable = 0;
        for (int i = 0; i < this.blockCount; i++) {
            totalAvailable += this.blocks[i].getAvailablePlotCount();
        }
        return totalAvailable;
    }

    public int getTotalPlotCount() {
        int total = 0;
        for (int i = 0; i < this.blockCount; i++) {
            total += this.blocks[i].getTotalPlotCount();
        }
        return total;
    }

    public String generateReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("==================================================\n");
        sb.append("SOCIETY REPORT: " + this.name + "\n");
        sb.append("Total Plots: " + getTotalPlotCount() + ", Available: " + getAvailablePlotCount() + "\n");
        sb.append("==================================================\n\n");

        for (int i = 0; i < this.blockCount; i++) {
            Block block = this.blocks[i];
            sb.append("--- BLOCK " + block.getBlockName() + " ---\n");

            sb.append(block.getLayoutSummary());
            sb.append("\n");

            sb.append("--- Detailed Plot List ---\n");
            Plot[][] plots = block.getPlots();
            for (int street = 0; street < plots.length; street++) {
                for (int plot = 0; plot < plots[street].length; plot++) {
                    sb.append(plots[street][plot].toString() + "\n");
                }
            }
            sb.append("\n");

            sb.append("--- Amenities ---\n");

            sb.append("Parks:\n");
            Park[] parks = block.getParks();
            for (int p = 0; p < block.getParkCount(); p++) {
                sb.append("  " + parks[p].toString() + "\n");
            }

            CommercialMarket market = block.getMarket();
            sb.append("Commercial Market:\n");
            sb.append("  " + market.toString() + "\n");
            Shop[] shops = market.getVacantShops();
            sb.append(String.format("  Vacant Shops (%d):\n", shops.length));
            for (int s = 0; s < shops.length; s++) {
                sb.append("    " + shops[s].toString() + "\n");
            }

            sb.append("\n");
        }

        return sb.toString();
    }
}