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
    public static void category_Search(String category){
        if (DataEntry.categories.containsKey(category)){
            for (int id:DataEntry.transactionCategories.keySet()){
                if (category.equalsIgnoreCase(DataEntry.transactionCategories.get(id))){
                    double amount=DataEntry.transactionAmounts.get(id);
                    String catagory=DataEntry.transactionCategories.get(id);
                    String dates=DataEntry.transactionDates.get(id);
                    String description=DataEntry.transactionDescriptions.get(id);
                    System.out.println("ID"+" "+id+" "+"->"+" "+amount+" "+category+" "+dates+" "+description);
                }
            }
        }
    }
    public static void printHighSpendDays(){
        String topDay="";
        double max=0;
        if (DataEntry.transactionDates.size()==0){
            System.out.println("No transaction are made yet.");
        } else{
            HashMap<String,Double> daysTotal= new HashMap<>(); // Temporary for collecting the day and there spending.
            for (int id:DataEntry.transactionCategories.keySet()){
                double amount=DataEntry.transactionAmounts.get(id);
                String dates=DataEntry.transactionDates.get(id);
                String[] parts = dates.split("-");
                int dayOfMonth = Integer.parseInt(parts[2]);
                String day = DataEntry.DAYS_OF_WEEK[(dayOfMonth - 1) % 7];
                if (daysTotal.containsKey(day)){
                    daysTotal.put(day,amount+daysTotal.get(day));
                } else{
                    daysTotal.put(day,amount);
                }
            }
            for (String day:daysTotal.keySet()){
                if(daysTotal.get(day)>max){
                    max=daysTotal.get(day);
                    topDay=day;
                }
            }
            System.out.printf("Highest spending day:"+" "+ topDay+"|"+" "+ "Total"+" "+max);
        }
    }
}
