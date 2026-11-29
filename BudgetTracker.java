import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;

public class BudgetTracker {
	private static final String budgetFile = "expenses.csv";
	public static void main(String[] args) {
		IO.println("Welcome to Budget Tracker!");
		double totalBudget = 500.00;
		String userBudget = IO.readln("Enter the total budget for the trip: ");
		try {
			double value = Double.parseDouble(userBudget.trim());
			if(value > 0) {
				totalBudget = value;
			}
		} catch (Exception e) {
			IO.println("Invalid amount. Setting the budget to $500.00");
		}
		boolean end = false;
		while(end == false) {
			int choice = printMenu();
			//used switch instead of if statements because it is cleaner in comparison to  multiple long if-else statements 
			switch(choice) {
				case 1 -> viewExpenses();
				case 2 -> addExpense();
				case 3 -> calculateEnd(totalBudget);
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
		IO.println("Select a Category:");
		IO.println("1. Transportation/Living");
		IO.println("2. Food");
		IO.println("3. Activities");
		String cat = IO.readln("Select a category (1-3): ");
		String category = "Activities";
		try {
			int num = Integer.parseInt(cat.trim());
			category = switch(num) {
				case 1 -> "Transportation";
				case 2 -> "Food";
				case 3 -> "Activities";
				default -> "Activities";
			};
		} catch (Exception e) {
			IO.println("Invalid input");
		}
		String description = IO.readln("Enter description (ex: groceries): ");	
		String amount = IO.readln("Enter amount (ex: 40.50): ");
		//Used true below to ensure that the information is being appended to the file and not overwritten
		try (PrintWriter pw  = new PrintWriter(new FileWriter(budgetFile, true))) {
			pw.println(category + "," + description + "," + amount);
			IO.println("Expense recorded to the CSV file");
		} catch (IOException e) {
			IO.println("Error saving expense");
		}
	}

	private static void calculateEnd(double totalBudget) {
		double totalSpent = 0.0;
		double transportSpent = 0.0;
		double foodSpent = 0.0;
		double activitiesSpent = 0.0;
		//Instead of hardcoding the budget for each category, I allocated the budget for each category by using the total budget and how important each category is during a trip
		double transportBudget = totalBudget * 0.40;
		double foodBudget = totalBudget * 0.30;
		double activitiesBudget = totalBudget * 0.30;
		try (BufferedReader br  = new BufferedReader(new FileReader(budgetFile))) {
			String line = "";
			while((line = br.readLine()) != null) {
				String[] arr  = line.split(",");
				if(arr.length >= 3) {
					String category = arr[0].trim();
					double amount = Double.parseDouble(arr[2].trim());
					totalSpent += amount;
					//Used a switch statement as it is cleaner for small changes then multiple if-else statements
					switch (category) {
						case "Transportation" -> transportSpent += amount;
						case "Food" -> foodSpent += amount;
						default -> activitiesSpent += amount;
					}
				}
			}
		} catch (IOException e) {
			IO.println("Error reading file");	
		} catch (NumberFormatException e) {
			IO.println("Error with information in the file");
		}
		double remaining = totalBudget - totalSpent;
		IO.println("Budget Summary");
		IO.println("Starting Budget: $" + String.format("%.2f", totalBudget));
		IO.println("Transportation/Living -> Spent: $" + String.format("%.2f", transportSpent) + " | Remaining: $" + String.format("%.2f", transportBudget - transportSpent));
		IO.println("Food -> Spent: $" + String.format("%.2f", foodSpent) + " | Remaining: $" + String.format("%.2f", foodBudget-foodSpent));
		IO.println("Activities -> Spent: $" + String.format("%.2f", activitiesSpent) + " | Remaining: $" + String.format("%.2f", activitiesBudget - activitiesSpent));
		IO.println("Total Spent: $" + String.format("%.2f", totalSpent));
		IO.println("Remaining: $" + String.format("%.2f", remaining));
	}	
}
