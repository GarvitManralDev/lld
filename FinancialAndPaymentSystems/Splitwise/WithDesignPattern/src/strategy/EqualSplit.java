package strategy;

public class EqualSplit implements SplitStrategy {
    @Override
    public double calculateShare(double amount, double value, int numberOfPeople) {
        return amount / numberOfPeople;         // total divided by everyone
    }
}
