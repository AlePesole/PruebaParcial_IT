import java.time.LocalDate;

public class Lager extends Beer implements Bottleable {
    private double fermentationTemperature;

    public Lager(String name, double alcohol, PackagingType packaging, double fermentationTemperature) {
        super(name, alcohol, packaging);
        if(packaging == PackagingType.KEG) {
            throw new IllegalArgumentException("Lager cannot be stored in KEG");
        }
        this.fermentationTemperature = fermentationTemperature;
    }

    public double getFermentationTemperature() {
        return fermentationTemperature;
    }

    @Override
    public String getBrewingProcess() {
        return getName() + " - Lager brewing: cold fermentation at " +
                fermentationTemperature + "°C for a smooth taste.";
    }

    @Override
    public String getBottleProcess() {
        return getName() + "- Bottling Lager in " + getPackaging() +
                ": carbonation and sealing process.";
    }
}
