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

}
