import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class Analytics {

    /**
     * Prints the current budget status for all categories
     * Shows limit amount spent and remaining balance
     */
    public static void printBudgetStatus() {
        // TODO: check if budgets is empty, print message if so
        // TODO: loop through Data.budgets.keySet()
        // TODO: print ex: "Food Limit: $500.00 Spent: $245.00 Remaining: $255.00"
    }



    /**
     * Prints each category as a percentage of total spending
     */
    public static void printCategoryBreakdown() {
        // TODO: check if categories is empty print message if so
        // TODO: loop through Data.categories.values() to calculate grand total
        // TODO: print ex: "Food: 45.2%"
    }



    /**
     * Prints all categories that have exceeded their monthly budget
     */
    public static void printBudgetAlerts() {
        // TODO: check if budgets is empty print message if so
        // TODO: loop through Data.budgets.keySet()
        // TODO: if spent > limit print warning
        // ex: "ALERT: Food over budget! Limit: $500.00 Spent: $520.00 Over by: $20.00"
    }

}
