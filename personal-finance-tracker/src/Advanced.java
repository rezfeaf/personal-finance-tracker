import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
public class Advanced {
    public static void saving_progress() {
        if (DataEntry.savingGoals.size()!=0) {
            for (String name : DataEntry.savingsGoals.keySet()) {
                double percentage = (DataEntry.currentSaving / DataEntry.savingGoals.get(name)) * 100;
                double remaining = (Double) DataEntry.savingGoals.get(name) - DataEntry.currentSaving;
                System.out.println(name + ":" +" "+ percentage +"%"+ " " + "|" +" "+ "$" + remaining + " " + "of" + " " + DataEntry.savingGoals.get(name));
            }
        } else{
            System.out.println("There is no savings");
        }
    }

}
