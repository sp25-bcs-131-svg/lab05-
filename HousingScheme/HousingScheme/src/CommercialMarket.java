public class CommercialMarket {
    private Shop[] shops;
    private int shopCount;
    private final String name;

    public CommercialMarket(String name, int shopCapacity) {
        this.name = name;
        this.shops = new Shop[shopCapacity];
        this.shopCount = 0;
        for (int i = 0; i < shopCapacity; i++) {
            String shopId = "Mkt-" + (i < 9 ? "0" : "") + (i + 1);
            Shop shop = new Shop(shopId, PlotType.COMM_SHOP.getBasePrice());
            this.shops[this.shopCount] = shop;
            this.shopCount++;
        }
    }

    public int getShopCount() { return this.shopCount; }

    public Shop findShop(String shopId) {
        for (int i = 0; i < this.shopCount; i++) {
            if (this.shops[i].getShopId().equals(shopId)) {
                return this.shops[i];
            }
        }
        return null;
    }

    public boolean bookShop(String shopId) {
        Shop shop = findShop(shopId);
        if (shop != null) {
            return shop.book();
        }
        return false;
    }

    public Shop[] getVacantShops() {
        int vacantCount = 0;
        for (int i = 0; i < this.shopCount; i++) {
            if (this.shops[i].isAvailable()) {
                vacantCount++;
            }
        }

        Shop[] vacantArray = new Shop[vacantCount];
        int fillIndex = 0;
        for (int i = 0; i < this.shopCount; i++) {
            if (this.shops[i].isAvailable()) {
                vacantArray[fillIndex] = this.shops[i];
                fillIndex++;
            }
        }
        return vacantArray;
    }

    public String toString() {
        Shop[] vacant = getVacantShops();
        return String.format("Commercial Market: %s Shops total, %d Vacant",
                this.shopCount, vacant.length);
    }
}