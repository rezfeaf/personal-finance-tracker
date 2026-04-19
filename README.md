# Personal Finance Tracker

## Authors
- Cemal
- Lucas Chow
- Abdul Rehman Hamid

## Tutorial Section
T10

## GitLab Repository
Final project repository: https://csgit.ucalgary.ca/abdulrehman.hamid1/personal-finance-tracker.git

TA has been added to the private GitLab repository.

## Description
A personal finance tracking application built in Java with a JavaFX graphical user interface.
The program allows users to create categories, log transactions, set budgets, track savings goals,
and view analytical breakdowns of their spending habits.
It also supports saving and loading data using CSV files so progress can be kept between program runs.

> **Note:** A legacy command-line version is also included (`Main.java`) and can be run separately without JavaFX.

## Requirements
- Java 25 recommended
- IntelliJ IDEA recommended for editing/running the source code
- JavaFX is included in the packaged JAR file

Note: The project was built and packaged using Java 25, so older Java versions may not run the JAR correctly.

## How to Run the Packaged JAR

The submitted project includes an executable JAR file located at:

```bash
out/artifacts/personal_finance_tracker_jar/personal-finance-tracker.jar
```

To run the GUI application from the command line, use:

```bash
java -jar out/artifacts/personal_finance_tracker_jar/personal-finance-tracker.jar
```

To start the program with previously saved CSV data, provide the filename prefix as a command-line argument:

```bash
java -jar out/artifacts/personal_finance_tracker_jar/personal-finance-tracker.jar mydata
```

For example, using `mydata` will attempt to load these three CSV files:

```bash
mydata_categories.csv
mydata_transactions.csv
mydata_savings.csv
```


## How to Compile

### GUI Version (JavaFX)
1. Make sure you have Java 11+ and the JavaFX SDK installed
2. Clone the repository from csgit.ucalgary.ca
3. Open the project in IntelliJ IDEA
4. Add the JavaFX SDK as a library in **File → Project Structure → Libraries**
5. Add the following VM options in your run configuration:
   ```
   --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml
   ```
6. Compile all Java files in the `src/` directory

### Command-Line Version
1. Make sure you have Java installed
2. Navigate to the `src/` directory
3. Compile with:
   ```
   javac *.java
   ```

## How to Run

### GUI Version (JavaFX)
Run `MainApp` as the entry point (with JavaFX VM options configured):
```
java MainApp
```
Or with a startup file to pre-load saved data:
```
java MainApp mydata
```

### Command-Line Version
```
java Main
```
Or with a startup file:
```
java Main mydata
```

Using a startup file loads saved CSV data with the filename prefix provided.

## File Structure

```text
personal-finance-tracker-main/
├── README.md
├── GUI_Sketch_Idea.png
├── UMLFINAL.pdf
├── out/
│   └── artifacts/
│       └── personal_finance_tracker_jar/
│           └── personal-finance-tracker.jar
├── src/
│   ├── MainApp.java            — JavaFX entry point, launches the GUI window
│   ├── MainController.java     — Controller for the main JavaFX scene
│   ├── AddDataController.java  — Controller for the add data JavaFX scene
│   ├── main.fxml               — FXML layout for the main application window
│   ├── addData.fxml            — FXML layout for the add data window
│   ├── style.css               — CSS stylesheet for the JavaFX user interface
│   ├── Main.java               — Legacy command-line entry point
│   ├── FinanceManager.java     — Manages categories, transactions, budgets, and savings goals
│   ├── Transaction.java        — Stores transaction information
│   ├── Category.java           — Stores category spending and budget information
│   ├── SavingsGoal.java        — Stores savings goal information
│   ├── FinancialItem.java      — Abstract parent class for shared financial item behaviour
│   ├── Reportable.java         — Interface for summary and report output
│   ├── TransactionType.java    — Enum for transaction types: EXPENSE and INCOME
│   ├── Analytics.java          — Budget and spending analytics functions
│   ├── Advanced.java           — Forecasting and advanced insight functions
│   └── FileHandler.java        — Saves and loads data using CSV files
└── test/
    └── DataTest.java           — JUnit tests for object and data layer functions
```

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
- Monthly forecast — predicted end-of-month total
- Clean slate — summary and reset of monthly data

## Saving and Loading Data
Data can be saved and loaded through the application (GUI menu or command-line options 16/17).

When saving, the program creates three CSV files using a filename prefix you provide.

Example using the prefix `mydata`:
- `mydata_categories.csv`
- `mydata_transactions.csv`
- `mydata_savings.csv`

## CSV File Format
The program stores saved data in three CSV files:

- `categories.csv` — stores category data:
  `name,totalSpent,budgetLimit`

- `transactions.csv` — stores transaction data:
  `id,amount,category,date,description,type`

- `savings.csv` — stores savings goal data:
  `name,targetAmount`

**Example entries:**
```
# categories.csv
Food,250.0,500.0

# transactions.csv
1,45.99,Food,2025-03-01,Groceries,EXPENSE

# savings.csv
Vacation,1500.0
```

## How to Run Tests
1. Make sure JUnit 5 is added to your project in IntelliJ
2. Right-click the test file in the `test/` directory
3. Click **Run**

Test file:
- `DataTest.java` — tests for object and data layer functions

## Date Format
When entering dates, use the format: `YYYY-MM-DD`
Example: `2025-03-01`

## Known Bugs / Limitations
- CSV loading assumes fields do not contain commas
- All three CSV files must be present for save/load to work correctly
- Date input must follow the format `YYYY-MM-DD`
- Invalid numeric input may cause errors if not handled properly
- Some files depend on matching `FinanceManager` methods and constructors across all team members