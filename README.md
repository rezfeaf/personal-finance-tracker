# Personal Finance Tracker

## Authors
- Cemal (Data Entry)
- Lucas Chow (General Analytics)
- Abdul Rehman Hamid (Forecasting & Advanced Features)

## Tutorial Section
T10

## Description
A command line personal finance tracking application built in Java.
The program allows users to log transactions, set budgets, track savings goals,
and view analytical breakdowns of their spending habits.

## How to Run
1. Make sure you have Java installed on your computer
2. Clone the repository from csgit.ucalgary.ca
3. Open the project in IntelliJ IDEA
4. Run Main.java

## File Structure
- `Main.java` — entry point, launches the menu
- `Data.java` — stores all data structures and data entry functions (Cemal)
- `Analytics.java` — budget and spending analytics functions (Lucas)
- `Advanced.java` — forecasting and advanced insight functions (AB)
- `AdvancedTesting.java` — JUnit tests for Advanced functions (AB)
- `AnalyticsTest.java` — JUnit tests for Analytics functions (Lucas)
- `DataTest.java` — JUnit tests for Data functions (Cemal)

## Features

### Data Entry
- Add a new expense category
- Log a transaction with amount, category, date and description
- Set or update a monthly budget for a category
- Set a savings goal

### General Reports
- View all transactions in chronological order
- View current budget status for all categories

### Analytical Insights
- Category breakdown — total spending per category as a percentage
- Budget alerts — categories that have exceeded their limit
- Monthly average — average daily spending
- Top 5 expenses — largest individual transactions

### Forecasting
- Savings progress — percentage toward each savings goal
- Category search — all transactions in a specific category
- High spend days — day of the week with the most spending
- Monthly forecast — predicted end of month total
- Clean slate — summary and reset monthly data

## Data Storage
All data is stored using Java HashMaps and arrays with no custom objects:
- `categories` — HashMap storing category names and total spent
- `budgets` — HashMap storing budget limits per category
- `savingsGoals` — HashMap storing savings goal targets
- `transactionAmounts` — HashMap storing transaction amounts by ID
- `transactionCategories` — HashMap storing transaction categories by ID
- `transactionDates` — HashMap storing transaction dates by ID
- `transactionDescriptions` — HashMap storing transaction descriptions by ID
- `DAYS_OF_THE_WEEK` — fixed String array of days
- `MONTHS` — fixed String array of months

## How to Run Tests
1. Make sure JUnit 5 is added to your project in IntelliJ
2. Right click the test file
3. Click Run

## Date Format
When entering dates please use the format: YYYY-MM-DD
Example: 2025-03-01
```
