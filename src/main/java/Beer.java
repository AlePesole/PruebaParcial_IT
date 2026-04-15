import java.time.LocalDate;

public abstract class Beer {
    private String name;
    private double alcohol;
    private PackagingType packaging;
    private LocalDate brewingDate;

    public Beer(String name, double alcohol, PackagingType packaging) {
        if(name == null) {
            throw new IllegalArgumentException("Name cannot be null.");
        }
        if(alcohol < 0) {
            throw new IllegalArgumentException("Alcohol cannot be negative.");
        }
        this.name = name;
        this.alcohol = alcohol;
        this.packaging = packaging;
        this.brewingDate = LocalDate.now();
    }

    public String getName() {
        return name;
    }

    public double getAlcohol() {
        return alcohol;
    }

    public PackagingType getPackaging() {
        return packaging;
    }

    public LocalDate getBrewingDate() {
        return brewingDate;
    }

    public abstract String getBrewingProcess();

    @Override
    public String toString() {
        return "Beer: " + name + ", alcohol: " + alcohol + ", packaging: " + packaging;
    }
}
