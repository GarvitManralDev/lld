package strategy;

// Strategy: one class per split type; a new type (e.g. by shares) = one new class, no edits to Expense
public interface SplitStrategy {
    // value: the person's amount (EXACT) or percent (PERCENTAGE); ignored for EQUAL
    double calculateShare(double amount, double value, int numberOfPeople);
}
