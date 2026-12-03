import enums.SplitType;
import model.Group;
import model.User;
import service.SplitwiseService;

import java.util.List;
import java.util.Map;

void main() {
    SplitwiseService splitwise = new SplitwiseService();

    User garvit = new User("u1", "Garvit", "garvit@mail.com", "9000000001");
    User rahul = new User("u2", "Rahul", "rahul@mail.com", "9000000002");
    User ayush = new User("u3", "Ayush", "ayush@mail.com", "9000000003");
    splitwise.addUser(garvit);
    splitwise.addUser(rahul);
    splitwise.addUser(ayush);

    Group trip = splitwise.createGroup("Goa Trip", List.of(garvit, rahul, ayush));

    // values: each person -> their amount (EXACT) or percent (PERCENTAGE); 0 for EQUAL

    // Scenario 1: EQUAL - Garvit pays 900, split 3 ways (300 each)
    System.out.println("========== SCENARIO 1: Equal split ==========");
    splitwise.addGroupExpense(trip, "Dinner", 900, garvit,
            Map.of(garvit, 0.0, rahul, 0.0, ayush, 0.0), SplitType.EQUAL);
    splitwise.showGroupBalance(trip);

    // Scenario 2: EXACT, no group - Rahul pays 1000 for a cab: Garvit 600, Rahul 400
    // (Garvit's 600 cancels against the 300 Rahul owed him -> Garvit owes Rahul 300)
    System.out.println("\n========== SCENARIO 2: Exact split ==========");
    splitwise.addExpense("Cab", 1000, rahul,
            Map.of(garvit, 600.0, rahul, 400.0), SplitType.EXACT);
    splitwise.showGroupBalance(trip);

    // Scenario 3: PERCENTAGE - Ayush pays 2000 for the hotel: Garvit 40%, Rahul 30%, Ayush 30%
    System.out.println("\n========== SCENARIO 3: Percentage split ==========");
    splitwise.addGroupExpense(trip, "Hotel", 2000, ayush,
            Map.of(garvit, 40.0, rahul, 30.0, ayush, 30.0), SplitType.PERCENTAGE);
    splitwise.showGroupBalance(trip);

    // Scenario 4: EQUAL, no group - Garvit pays 400 for a movie with Ayush; Ayush owes 200
    System.out.println("\n========== SCENARIO 4: Equal split, two people ==========");
    splitwise.addExpense("Movie", 400, garvit,
            Map.of(garvit, 0.0, ayush, 0.0), SplitType.EQUAL);
    splitwise.showGroupBalance(trip);

    // Scenario 5: settle up, then one user's view
    System.out.println("\n========== SCENARIO 5: Settle up ==========");
    splitwise.settleUp(garvit, rahul, 300);
    splitwise.showBalance(garvit);
    splitwise.showBalance(ayush);
}
