package model;

import enums.SplitType;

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
        for (Map.Entry<User, Double> entry : values.entrySet()) {
            double share = calculateShare(entry.getValue(), values.size());
            splits.add(new Split(entry.getKey(), share));
        }
    }

    private double calculateShare(double value, int numberOfPeople) {
        switch (splitType) {
            case EXACT:
                return value;
            case PERCENTAGE:
                return amount * value / 100;
            default:
                return amount / numberOfPeople;
        }
    }

    public List<Split> getSplits() { return splits; }
}
