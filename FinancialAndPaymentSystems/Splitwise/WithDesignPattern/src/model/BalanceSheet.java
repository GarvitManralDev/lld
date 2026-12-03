package model;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

// Net amount owed between every pair of users, keyed by userId
// balances["A"]["B"] =  30 -> A owes B 30
// balances["B"]["A"] = -30 -> the mirror entry, always kept in sync
public class BalanceSheet {
    private final Map<String, Map<String, Double>> balances = new HashMap<>();

    public void updateBalance(User from, User to, double amount) {
        add(from.getUserId(), to.getUserId(), amount);
        add(to.getUserId(), from.getUserId(), -amount);
    }

    private void add(String from, String to, double amount) {
        Map<String, Double> row = balances.computeIfAbsent(from, id -> new HashMap<>());
        double net = row.getOrDefault(to, 0.0) + amount;
        row.put(to, net);
    }

    // Checks this user against every other user and prints who owes whom
    public void showBalance(User user, Collection<User> allUsers) {
        boolean settled = true;
        Map<String, Double> row = balances.getOrDefault(user.getUserId(), new HashMap<>());
        for (User other : allUsers) {
            double net = row.getOrDefault(other.getUserId(), 0.0);
            if (net > 0) {
                System.out.println(user.getName() + " owes " + other.getName() + " " + net);
                settled = false;
            } else if (net < 0) {
                System.out.println(other.getName() + " owes " + user.getName() + " " + (-net));
                settled = false;
            }                                   // net == 0: settled, nothing to show
        }
        if (settled) {
            System.out.println(user.getName() + ": all settled up");
        }
    }

    // Only the "A owes B" direction between members, so each debt shows once
    public void showGroupBalance(Group group) {
        System.out.println("Balances in " + group.getName() + ":");
        for (User from : group.getMembers()) {
            Map<String, Double> row = balances.getOrDefault(from.getUserId(), new HashMap<>());
            for (User to : group.getMembers()) {
                double owed = row.getOrDefault(to.getUserId(), 0.0);
                if (owed > 0) {
                    System.out.println("  " + from.getName() + " owes " + to.getName() + " " + owed);
                }
            }
        }
    }
}
