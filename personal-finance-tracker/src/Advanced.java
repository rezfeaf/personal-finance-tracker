import java.util.*;

public class Advanced {
    public static void saving_progress() {
        if (Data.savingsGoals.size()!=0) {
            for (String name : Data.savingsGoals.keySet()) {
                double percentage = (Data.currentSavings / Data.savingsGoals.get(name)) * 100;
                double remaining = (Double) Data.savingsGoals.get(name) - Data.currentSavings;
                System.out.println(name + ":" +" "+ percentage +"%"+ " " + "|" +" "+ "$" + remaining + " " + "of" + " " + Data.savingsGoals.get(name));
            }
        } else{
            System.out.println("There is no savings");
        }
    }
    public static void category_Search(String category){
        if (Data.categories.containsKey(category)){
            for (int id:Data.transactionCategories.keySet()){
                if (category.equalsIgnoreCase(Data.transactionCategories.get(id))){
                    double amount=Data.transactionAmounts.get(id);
                    String catagory=Data.transactionCategories.get(id);
                    String dates=Data.transactionDates.get(id);
                    String description=Data.transactionDescriptions.get(id);
                    System.out.println("ID"+" "+id+" "+"->"+" "+amount+" "+category+" "+dates+" "+description);
                }
            }
        }
    }
    public static void printHighSpendDays(){
        String topDay="";
        double max=0;
        if (Data.transactionDates.size()==0){
            System.out.println("No transaction are made yet.");
        } else{
            HashMap<String,Double> daysTotal= new HashMap<>(); // Temporary for collecting the day and there spending.
            for (int id:Data.transactionCategories.keySet()){
                double amount=Data.transactionAmounts.get(id);
                String dates=Data.transactionDates.get(id);
                String[] parts = dates.split("-");
                int dayOfMonth = Integer.parseInt(parts[2]);
                String day = Data.DAYS_OF_THE_WEEK[(dayOfMonth - 1) % 7];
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
    public static void printMonthlyForecast(){
        if (Data.transactionAmounts.size()==0){
            System.out.println("There is no transaction yet");
        } else{
            double total=0;
            int uniquedays=0;
            for (int id:Data.transactionAmounts.keySet()){
                total=total+Data.transactionAmounts.get(id);
            }

            Set<Integer>days = new HashSet<>();
            for (String date:Data.transactionDates.values()){
                String[] parts = date.split("-");
                int dayOfMonth = Integer.parseInt(parts[2]);
                days.add(dayOfMonth);
            }
            uniquedays=days.size();
            double dailyAverage = total / uniquedays;
            double forecast = dailyAverage * 30;
            System.out.println("Forecast:"+" "+forecast+" "+"ny the end of the month");

        }
    }
    public static void cleanSlate(){
        if (Data.transactionAmounts.size()==0){
            System.out.println("No transaction found");
        } else{
            for (String name: Data.categories.keySet()){
                System.out.println("Summary of your account\n"+"Category:"+" "+name+" "+"Amount:"+" "+Data.categories.get(name));
            }
            Data.transactionAmounts.clear();
            Data.transactionDates.clear();
            Data.transactionCategories.clear();
            Data.transactionDescriptions.clear();
            for (String name:Data.categories.keySet()){
                Data.categories.put(name,0.0);
            }
            Data.currentSavings=0;
            Data.nextTransactionID=1;
            System.out.println("Monthly data archived and reset successfully");
        }
    }
}
