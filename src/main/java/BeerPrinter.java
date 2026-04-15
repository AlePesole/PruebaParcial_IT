import java.util.List;

public class BeerPrinter {
    public void print(List<Beer> beers) {
        for (Beer beer : beers) {
            System.out.println(beer);
        }
    }

    public void printBrewingProcess(List<Beer> beers) {
        for (Beer beer : beers) {
            System.out.println(beer.getBrewingProcess());
        }
    }
}
