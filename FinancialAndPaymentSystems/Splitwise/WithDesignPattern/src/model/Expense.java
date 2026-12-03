package model;

import enums.SplitType;
import factory.SplitStrategyFactory;
import strategy.SplitStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class Expense {
    private final String expenseId;
    private final String description;
    private final double amount;
    private final User paidBy;
    private final SplitType splitType;
    private final List<Split> splits = new ArrayList<>();

    // values: each person -> their amount (EXACT) or percent (PERCENTAGE); ignored for EQUAL
    public Expense(String description, double amount, User paidBy, SplitType splitType, Map<User, Double> values) {
        this.expenseId = UUID.randomUUID().toString().substring(0, 8);
        this.description = description;
        this.amount = amount;
        this.paidBy = paidBy;
        this.splitType = splitType;
        SplitStrategy strategy = SplitStrategyFactory.getStrategy(splitType);     // EqualSplit / ExactSplit / PercentSplit
        for (Map.Entry<User, Double> entry : values.entrySet()) {
            double share = strategy.calculateShare(amount, entry.getValue(), values.size());
            splits.add(new Split(entry.getKey(), share));
        }
    }

    public List<Split> getSplits() { return splits; }
}
