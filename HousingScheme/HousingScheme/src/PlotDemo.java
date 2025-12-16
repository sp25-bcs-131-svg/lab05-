public class PlotDemo {
    public static void main(String args[]) {
        System.out.println("--- Plot & CornerPlot Unit Demo ---");

        Plot regularPlot = new Plot(
                "1-001",
                PlotType.RES_5_MARLA,
                ShapeType.RECTANGLE,
                new double[]{25.0, 45.0}
        );
        System.out.println("Initial: " + regularPlot);

        CornerPlot cornerPlot = new CornerPlot(
                "1-004",
                PlotType.RES_5_MARLA,
                ShapeType.RECTANGLE,
                new double[]{25.0, 45.0, 10.0}
        );
        System.out.println("Corner:  " + cornerPlot);

        System.out.println(
                "  > Price Check: Base=" + PlotType.RES_5_MARLA.getBasePrice()
        );


        System.out.println("===== CITY HOUSING SYSTEM =====\n");
        CityHousing city = new CityHousing("Lahore");
        HousingSociety society = new HousingSociety("Green Valley Society");

        city.addSociety(society);

        System.out.println(">>> INITIAL SOCIETY STATE <<<\n");
        System.out.println(society.generateReport());

        System.out.println(">>> BOOKING SOME PLOTS <<<\n");
        city.bookPlot("Green Valley Society", "A", "1-004"); // corner plot
        city.bookPlot("Green Valley Society", "B", "2-005");
        city.bookPlot("Green Valley Society", "C", "3-008");

        Block blockA = society.findBlock("A");
        CommercialMarket marketA = blockA.getMarket();
        marketA.bookShop("Mkt-01");
        marketA.bookShop("Mkt-02");

        System.out.println(">>> UPDATED SOCIETY STATE <<<\n");
        System.out.println(society.generateReport());

        System.out.println(">>> SEARCH FIRST AVAILABLE 1 KANAL CORNER PLOT <<<\n");
        Plot specialPlot = city.findFirstAvailableRes1KanalCornerPlot();
        if (specialPlot != null) {
            System.out.println("Found: " + specialPlot);
        } else {
            System.out.println("No available 1 Kanal corner plot found.");
        }


    }
}
