package strategy;

public class ExactSplit implements SplitStrategy {
    @Override
    public double calculateShare(double amount, double value, int numberOfPeople) {
        return value;                           // the person owes exactly this amount
    }
}
