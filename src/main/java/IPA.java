public class IPA extends Beer implements Bottleable {
    private double hopQuantity;

    public IPA(String name, double alcohol, PackagingType packaging, double hopQuantity) {
        super(name, alcohol, packaging);
        if(hopQuantity < 0){
            throw new IllegalArgumentException("Hop quantity cannot be negative");
        }
        if(packaging == PackagingType.KEG) {
            throw new IllegalArgumentException("Ipa cannot be stored in KEG");
        }
        this.hopQuantity = hopQuantity;
    }

    @Override
    public String getBrewingProcess() {
        return  getName() + " - IPA brewing: high hop content (" +
                hopQuantity + "g) for strong bitterness and aroma.";
    }

    @Override
    public String getBottleProcess() {
        return getName() + " - Bottling IPA in " + getPackaging() + ": preserving hop aroma.";
    }
}
