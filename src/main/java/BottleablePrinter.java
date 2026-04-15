import java.util.List;

public class BottleablePrinter {
    public void printBottleProcess(List<Bottleable> bottleables) {
        for (Bottleable bottleable : bottleables) {
            System.out.println(bottleable.getBottleProcess());
        }
    }
}
