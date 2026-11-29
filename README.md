# Budget Tracker

Java command-line tool that allows users to input each expense and track the remaining budget after each transaction occurs.

## The Problem 

When I go on trips with my family and friends, I usually keep track of all my money spent by collecting the bills or keeping track on the notes app. As a result, I often forget to track a few transactions that occurred or lose track completely which causes me to spend more than I initially wanted too. I want to solve this problem so that I do not go above the budget that I set. 

## Goal

I want to build a java command-line tool that allows users to input their expenses. The users input is appended to a CSV file and then the remaining budget is printed out. This will prevent people from overspending during trips as they can see how much money is remaining in their budget after each transaction. 

## How It Works (MVP Scope)

- Java command-line tool that allows users to input their budget and all their expenses during the trip
- User input is appended to the CSV file 
- File is read and remaining budget is calculated and then printed out

[System diagram](docs/systemdiagramnew.pdf)

## Tech Stack

- **Language:** Java
- **Libraries:** java.io.FileWriter, java.io.PrintWriter, java.io.BufferedReader, java.io.FileReader, java.io.IOException
- **External tools:** None

## Cloning

- Install Java if it is not already installed
- Type this into terminal:
  - git clone [https://github.com/krishashah1/CS193-FinalProject.git](https://github.com/krishashah1/CS193-FinalProject.git)
  - cd CS193-FinalProject
- Compile the class and run it:
  - javac BudgetTracker.java
  - java BudgetTracker

## Roadmap

- [x] Users are able to enter in their budget
- [x] Budget is split into different categories
- [x] Users pick from different options  
- [x] Users are able to add an expense, view all their expenses, and view their remaining budget
- [x] Users enter an expense into a category with a description and the amount
- [x] Users expense are added to the CSV file with PrintWriter
- [x] Users expenses are read and calculated from the CSV file with BufferedReader
- [x] Summary of money remaining in each category is printed out for the user to see 

## Demo

Video Walkthrough: https://drive.google.com/file/d/1-G8yEyDS4nFGX8NxU79UD-ycge3k9hn8/view?usp=sharing

## Author

Krisha Shah, https://github.com/krishashah1
