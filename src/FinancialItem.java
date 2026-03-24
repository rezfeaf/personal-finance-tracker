public abstract class FinancialItem {
    protected String name;
    public FinancialItem(String Name){
        this.name=Name;
    }
    public String getName(){
        return this.name;
    }
    public void setName(String newname){
        this.name=newname;
    }
    abstract String getDetails();
    public String toString(){
        return getDetails();
    }
}
