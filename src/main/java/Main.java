import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        BeerRegistry beerRegistry = new BeerRegistry();

        Lager lager = new Lager("Classic Lager", 4.5,
                PackagingType.BOTTLE, 10);

        IPA ipa = new IPA("Hoppy IPA", 6.5,
                PackagingType.CAN, 50);

        Stout stout = new Stout("Dark Stout", 7.0,
                PackagingType.KEG, "Roasted Barley");

        beerRegistry.addBeer(lager);
        beerRegistry.addBeer(ipa);
        beerRegistry.addBeer(stout);

        BeerPrinter printer = new BeerPrinter();

        System.out.println("• ALL BEERS");
        printer.print(beerRegistry.getAllBeers());

        System.out.println("\n• BEERS > 5° ALCOHOL");
        printer.print(beerRegistry.filterByAlcoholPercentage(5));

        System.out.println("\n• BREWING PROCESS");
        printer.printBrewingProcess(beerRegistry.getAllBeers());

        BottleablePrinter printer2 = new BottleablePrinter();
        System.out.println("\n• BOTTLING PROCESS ");
        printer2.printBottleProcess(beerRegistry.filterByBottleable());
    }
}
