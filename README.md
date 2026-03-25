# Personal Finance Tracker

## Authors
- Cemal
- Lucas Chow
- Abdul Rehman Hamid

## Tutorial Section
T10

## Description
A command line personal finance tracking application built in Java.
The program allows users to create categories, log transactions, set budgets, track savings goals,
and view analytical breakdowns of their spending habits.
It also supports saving and loading data using CSV files so progress can be kept between program runs.

## How to Compile
1. Make sure you have Java installed on your computer
2. Clone the repository from csgit.ucalgary.ca
3. Open the project in IntelliJ IDEA
4. Compile all Java files using:
   javac *.java

## How to Run
1. Run the program normally with:
   java Main
2. Run the program with a startup file using:
   java Main mydata

Using a startup file loads saved CSV data with the filename prefix provided.

## File Structure
- `Main.java` — entry point, launches the menu
- `FinanceManager.java` — manages categories, transactions, budgets, and savings goals
- `Transaction.java` — stores transaction information
- `Category.java` — stores category spending and budget information
- `SavingsGoal.java` — stores savings goal information
- `FinancialItem.java` — abstract parent class for shared financial item behavior
- `Reportable.java` — interface for summary and report output
- `TransactionType.java` — enum for transaction types
- `Analytics.java` — budget and spending analytics functions
- `Advanced.java` — forecasting and advanced insight functions
- `FileHandler.java` — saves and loads data using CSV files
- `AdvancedTesting.java` — JUnit tests for Advanced functions
- `AnalyticsTest.java` — JUnit tests for Analytics functions
- `DataTest.java` — JUnit tests for object and data layer functions

## Features

### Data Entry
- Add a new expense category
- Log a transaction with amount, category, date, description, and type
- Set or update a monthly budget for a category
- Set a savings goal

### General Reports
- View all transactions
- View current budget status for all categories

### Analytical Insights
- Category breakdown — total spending per category as a percentage
- Budget alerts — categories that have exceeded their limit
- Monthly average — average daily spending
- Top 5 expenses — largest individual transactions

### Forecasting
- Savings progress — percentage toward each savings goal
- Category search — all transactions in a specific category
- High spend days — highest spending date based on total spending
- Monthly forecast — predicted end of month total
- Clean slate — summary and reset monthly data

## Saving and Loading Data
The program supports saving and loading data through the menu:
- **Option 17** — Save data to file
- **Option 18** — Load data from file

When saving, the program creates three CSV files using the filename prefix entered by the user.

Example using the prefix `mydata`:
- `mydata_categories.csv`
- `mydata_transactions.csv`
- `mydata_savings.csv`

## CSV File Format
The program stores saved data in three CSV files:

- `categories.csv` — stores category data in the format:
  `name,totalSpent,budgetLimit`

- `transactions.csv` — stores transaction data in the format:
  `id,amount,category,date,description,type`

- `savings.csv` — stores savings goal data in the format:
  `name,targetAmount`

Example category entry:
`Food,250.0,500.0`

Example transaction entry:
`1,45.99,Food,2025-03-01,Groceries,EXPENSE`

Example savings entry:
`Vacation,1500.0`

## How to Run Tests
1. Make sure JUnit 5 is added to your project in IntelliJ
2. Right click the test file
3. Click Run

Test files include:
- `AdvancedTesting.java`
- `AnalyticsTest.java`
- `DataTest.java`

## Date Format
When entering dates please use the format: YYYY-MM-DD
Example: 2025-03-01

## Known Bugs / Limitations
- CSV loading assumes fields do not contain commas
- All three CSV files must be present for save/load to work correctly
- Date input must follow the format YYYY-MM-DD
- Invalid numeric input may cause errors if not handled properly
- Some files depend on matching `FinanceManager` methods and constructors across all team members