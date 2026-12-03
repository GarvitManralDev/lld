package model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Group {
    private final String groupId;
    private final String name;
    private final List<User> members = new ArrayList<>();
    private final List<Expense> expenses = new ArrayList<>();

    public Group(String name, List<User> members) {
        this.groupId = UUID.randomUUID().toString().substring(0, 8);
        this.name = name;
        for (User user : members) {
            addMember(user);
        }
    }

    public void addMember(User user) {
        if (!members.contains(user)) {
            members.add(user);
        }
    }

    public void removeMember(User user) {
        members.remove(user);
    }

    public void addExpense(Expense expense) {
        expenses.add(expense);
    }

    public String getGroupId() { return groupId; }
    public String getName() { return name; }
    public List<User> getMembers() { return List.copyOf(members); }
}
