//Name: Jamal

import java.util.HashMap;
import java.util.ArrayList;

public class Data{
    //Making a fixed array of valid days of the week and months of the year
    public static final String[] DAYS_OF_THE_WEEK = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday","Saturday","Sunday"};
    public static final String[] MONTHS = {"January", "February","March","April","May","June","July","August","September","October","November","December"};

    //Adding shared data structures using hashmaps, Categories, Budget, and savings goal
    public static HashMap<String, Double> categories = new HashMap<>();
    public static HashMap<String, Double> budgets = new HashMap<>();
    public static HashMap<String, Double> savingsGoals = new HashMap<>();

    //Adding current savings variable set as 0
    public static double currentSavings = 0.0;
}
