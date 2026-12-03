package strategy;

public class PercentSplit implements SplitStrategy {
    @Override
    public double calculateShare(double amount, double value, int numberOfPeople) {
        return amount * value / 100;            // value% of the total
    }
}
