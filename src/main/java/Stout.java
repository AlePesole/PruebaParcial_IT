public class Stout extends Beer {
    private String maltaType;

    public Stout(String name, double alcohol, PackagingType packaging, String maltaType) {
        super(name, alcohol, packaging);
        if(maltaType == null){
            throw new IllegalArgumentException("maltaType cannot be null");
        }
        if(packaging == PackagingType.BOTTLE || packaging == PackagingType.CAN) {
            throw new IllegalArgumentException("Stout can only be stored in Keg");
        }
        this.maltaType = maltaType;
    }

    @Override
    public String getBrewingProcess() {
        return getName() + " - Stout brewing: roasted malt (" +
                maltaType + ") for dark color and rich flavor.";
    }
}
