public class Shop {
    private final String shopId;
    private final long pricePkR;
    private boolean isAvailable;

    public Shop(String shopId, long pricePkR) {
        this.shopId = shopId;
        this.pricePkR = pricePkR;
        this.isAvailable = true;
    }

    public String getShopId() { return this.shopId; }
    public boolean isAvailable() { return this.isAvailable; }
    public long getPricePkR() { return this.pricePkR; }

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
        String status = this.isAvailable ? "Vacant" : "Rented";
        String priceStr = String.valueOf(this.pricePkR);
        return String.format("Shop %s (COMM_SHOP, Price %s PKR) - %s",
                this.shopId, priceStr, status);
    }
}