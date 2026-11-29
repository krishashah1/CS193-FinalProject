import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;

public class BudgetTracker {
	private static final String budgetFile = "expenses.csv";
	public static void main(String[] args) {
		IO.println("Welcome to Budget Tracker!");
		boolean end = false;
		while(end == false) {
			//printMenu handles the users input and returns the choice they made, which is then entered into the switch statements
			int choice = printMenu();
			//used switch instead of if statements because it is cleaner in comparison to a multiple long if-else statements 
			switch(choice) {
				case 1 -> viewExpenses();
				case 2 -> addExpense();
				case 3 -> calculateEnd(500.00);
				case 4 -> {
					IO.println("Goodbye!");
					end = true;
				}
				default -> IO.println("Invalid. Chose a number between 1 and 4!");
			}
			

		}

	}


	private static int printMenu() {
		IO.println("Main Menu");
		IO.println("1. View Expenses");
		IO.println("2. Add Expense");
		IO.println("3. Calculate Remaining Budget");
		IO.println("4. Exit Budget Tracker");
		String input = IO.readln("Choose an option: ");
		if(input == null) {
			return -1;
		}	
		try {
			return Integer.parseInt(input.trim());
		} catch (Exception e) {
			return -1;
		}
	}	

	private static void viewExpenses() {
		IO.println("Expenses");
		try(BufferedReader br = new BufferedReader(new FileReader(budgetFile))) {
			String line = "";
			boolean info = false;
			while((line = br.readLine()) != null) {
				info = true;
				IO.println(line);
			}
			if(info == false){
				IO.println("No expenses are in the file");
			}
		} catch (IOException e) {
			IO.println("No expenses are in the file");
		}
	}

	private static void addExpense(){
		String description = IO.readln("Enter description (ex: groceries): ");	
		String amount = IO.readln("Enter amount (ex: 40.50): ");
		try (PrintWriter pw  = new PrintWriter(new FileWriter(budgetFile, true))) {
			pw.println(description + "," + amount);
			IO.println("Expense recorded to the CSV file");
		} catch (IOException e) {
			IO.println("Error saving expense");
		}
	}

	private static void calculateEnd(double totalBudget) {
		double totalSpent = 0.0;
		try (BufferedReader br  = new BufferedReader(new FileReader(budgetFile))) {
			String line = "";
			while((line = br.readLine()) != null) {
				String[] parts = line.split(",");
				if(parts.length >= 2) {
					double amount = Double.parseDouble(parts[1].trim());
					totalSpent += amount;
				}
			}
		} catch (IOException e) {
			IO.println("Error reading file");	
		} catch (NumberFormatException e) {
			IO.println("Error with information in the file");
		}
		double remaining = totalBudget - totalSpent;
		IO.println("Starting Budget: $" + String.format("%.2f", totalBudget));
		IO.println("Total Spent: $" + String.format("%.2f", totalSpent));
		IO.println("Remaining: $" + String.format("%.2f", remaining));
	}	
}
