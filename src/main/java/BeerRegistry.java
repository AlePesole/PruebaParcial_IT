import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class BeerRegistry {
    private List<Beer> beers;

    BeerRegistry() {
        beers = new ArrayList<>();
    }

    public void addBeer(Beer beer) {
        beers.add(beer);
    }

    public List<Beer> getAllBeers() {
        return List.copyOf(beers);
    }

    public List<Beer> filterByAlcoholPercentage(double alcoholPercentage) {
        return beers.stream()
                .filter(b -> b.getAlcohol() > alcoholPercentage)
                .collect(Collectors.toList());
    }

    public List<Bottleable> filterByBottleable() {
        return beers.stream()
                .filter(b -> b instanceof Bottleable)
                .map(Bottleable.class::cast)
                .collect(Collectors.toList());
    }
}
