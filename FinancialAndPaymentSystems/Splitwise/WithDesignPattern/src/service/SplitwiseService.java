package service;

import enums.SplitType;
import model.BalanceSheet;
import model.Expense;
import model.Group;
import model.Split;
import model.User;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SplitwiseService {
    private final Map<String, User> users = new HashMap<>();
    private final Map<String, Group> groups = new HashMap<>();
    private final BalanceSheet balanceSheet = new BalanceSheet();

    public void addUser(User user) {
        users.put(user.getUserId(), user);
    }

    public Group createGroup(String name, List<User> members) {
        Group group = new Group(name, members);
        groups.put(group.getGroupId(), group);
        return group;
    }

    // Expense inside a group: saved to the group, then balances are updated
    public synchronized void addGroupExpense(Group group, String description, double amount, User paidBy,
                                             Map<User, Double> values, SplitType splitType) {
        Expense expense = new Expense(description, amount, paidBy, splitType, values);
        group.addExpense(expense);
        updateBalances(expense, paidBy);
        System.out.println(paidBy.getName() + " paid " + amount + " for '" + description + "' in " + group.getName());
    }

    // Expense between users, no group: only balances are updated
    public synchronized void addExpense(String description, double amount, User paidBy,
                                        Map<User, Double> values, SplitType splitType) {
        Expense expense = new Expense(description, amount, paidBy, splitType, values);
        updateBalances(expense, paidBy);
        System.out.println(paidBy.getName() + " paid " + amount + " for '" + description + "'");
    }

    // Everyone except the payer now owes the payer their share
    private void updateBalances(Expense expense, User paidBy) {
        for (Split split : expense.getSplits()) {
            if (split.getUser() != paidBy) {
                balanceSheet.updateBalance(split.getUser(), paidBy, split.getAmount());
            }
        }
    }

    // "from" pays "to" back
    public synchronized void settleUp(User from, User to, double amount) {
        balanceSheet.updateBalance(from, to, -amount);
        System.out.println(from.getName() + " paid " + to.getName() + " " + amount);
    }

    public void showBalance(User user) {
        balanceSheet.showBalance(user, users.values());
    }

    public void showGroupBalance(Group group) {
        balanceSheet.showGroupBalance(group);
    }
}
